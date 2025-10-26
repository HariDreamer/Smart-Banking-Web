// ✅ Backend base URL
const BASE_URL = "http://localhost:8080/api";

// =============================
// 🔐 USER SESSION MANAGEMENT
// =============================
function getLoggedUser() {
  return localStorage.getItem("username");
}

function getUserEmail() {
  return localStorage.getItem("email");
}

function logout() {
  localStorage.removeItem("username");
  localStorage.removeItem("email");
  window.location.href = "index.html";
}

// Redirect to login if not logged in
if (window.location.pathname.includes("dashboard.html") && !getLoggedUser()) {
  window.location.href = "index.html";
}

// =============================
// ⚙️ DASHBOARD INITIALIZATION
// =============================
window.addEventListener("DOMContentLoaded", async () => {
  const username = getLoggedUser();
  const email = getUserEmail();
  if (!username) return;

  document.getElementById("userName").textContent = username;
  document.querySelector(".avatar").textContent = username
    .charAt(0)
    .toUpperCase();
  document.getElementById("userEmail").textContent =
    email || `${username}@smartbank.com`;

  await loadDashboard(username);
  setupSearch();
});

// =============================
// 📊 LOAD DASHBOARD DATA
// =============================
async function loadDashboard(username) {
  try {
    // Fetch total balance
    const balanceResponse = await fetch(
      `${BASE_URL}/balance?username=${username}`
    );
    const totalBalance = await balanceResponse.json();
    document.getElementById(
      "totalBalance"
    ).textContent = `₹${totalBalance.toFixed(2)}`;

    // Fetch accounts
    const accResponse = await fetch(
      `${BASE_URL}/accounts?username=${username}`
    );
    const accounts = await accResponse.json();
    document.getElementById(
      "accountsCount"
    ).textContent = `${accounts.length} accounts`;
    document.getElementById("totalaccounts").textContent = accounts.length;
    renderAccounts(accounts);

    // Fetch all transactions
    const txResponse = await fetch(`${BASE_URL}/transactions`);
    let transactions = await txResponse.json();

    // ✅ Filter only logged-in user’s transactions
    transactions = transactions.filter(
      (tx) =>
        tx.fromAccountHolder === username || tx.toAccountHolder === username
    );

    // ✅ Display recent 5 user transactions
    renderTransactions(transactions.slice(-4));

    // ✅ Calculate "today's deposits" correctly (handles timezones)
    const now = new Date();
    const yesterday = new Date(now.getTime() - 24 * 60 * 60 * 1000);

    const todayDeposits = transactions
      .filter((tx) => {
        if (tx.type !== "DEPOSIT") return false;
        const txTime = new Date(tx.timestamp);
        return txTime >= yesterday && txTime <= now;
      })
      .reduce((sum, tx) => sum + tx.amount, 0);

    document.getElementById(
      "todayDeposits"
    ).textContent = `₹${todayDeposits.toFixed(2)}`;
  } catch (error) {
    console.error("Error loading dashboard:", error);
    showToast("Error fetching dashboard data ❌");
  }
}

// =============================
// 🧾 RENDER ACCOUNTS
// =============================
function renderAccounts(accounts) {
  const list = document.getElementById("accountsList");
  list.innerHTML = "";

  if (!accounts || accounts.length === 0) {
    list.innerHTML = "<p class='muted'>No accounts found.</p>";
    return;
  }

  accounts.forEach((acc) => {
    const div = document.createElement("div");
    div.classList.add("list-item");
    div.innerHTML = `
      <div>
        <strong>${acc.accountType}</strong><br />
        <small class="muted">${acc.accountNumber}</small>
      </div>
      <div>
        <strong>₹${acc.balance.toFixed(2)}</strong>
      </div>
    `;
    list.appendChild(div);
  });
}

// =============================
// 💳 RENDER TRANSACTIONS
// =============================
function renderTransactions(transactions) {
  const list = document.getElementById("recentTx");
  list.innerHTML = "";

  if (!transactions || transactions.length === 0) {
    list.innerHTML = "<p class='muted'>No recent transactions.</p>";
    return;
  }

  transactions
    .slice()
    .reverse()
    .forEach((tx) => {
      const div = document.createElement("div");
      div.classList.add("list-item");

      const typeEmoji =
        tx.type === "DEPOSIT"
          ? "➕"
          : tx.type === "WITHDRAW"
          ? "➖"
          : tx.type === "TRANSFER"
          ? "🔁"
          : "💰";

      const date = new Date(tx.timestamp).toLocaleString();

      div.innerHTML = `
        <div>
          <strong>${typeEmoji} ${tx.type}</strong><br/>
          <small class="muted">${date}</small>
        </div>
        <div>
          <strong>₹${tx.amount.toFixed(2)}</strong>
        </div>
      `;
      list.appendChild(div);
    });
}

// =============================
// 🧩 CREATE ACCOUNT MODAL
// =============================
function openCreateAccount() {
  document.getElementById("modal").classList.remove("hidden");
}

function closeModal() {
  document.getElementById("modal").classList.add("hidden");
}

// =============================
// 🏦 CREATE ACCOUNT
// =============================
async function createAccount(event) {
  event.preventDefault();

  const username = getLoggedUser();
  const accountType = document.getElementById("accType").value;
  const initialDeposit = parseFloat(
    document.getElementById("accInitial").value
  );

  if (!username) {
    showToast("Please login first ❌");
    return;
  }

  try {
    const response = await fetch(
      `${BASE_URL}/account?username=${username}&accountType=${accountType}`,
      { method: "POST" }
    );

    if (!response.ok) throw new Error("Failed to create account");

    const account = await response.json();
    showToast(`✅ Account created: ${account.accountNumber}`);

    // Deposit initial amount if entered
    if (initialDeposit > 0) {
      await fetch(
        `${BASE_URL}/deposit?accountNumber=${account.accountNumber}&amount=${initialDeposit}`,
        { method: "POST" }
      );
    }

    closeModal();
    await loadDashboard(username);
  } catch (error) {
    console.error("Error creating account:", error);
    showToast("Error creating account ❌");
  }
}

// =============================
// 🔍 GLOBAL SEARCH BAR
// =============================
function setupSearch() {
  const input = document.getElementById("globalSearch");
  if (!input) return;

  input.addEventListener("input", (e) => {
    const query = e.target.value.toLowerCase();
    const accounts = document.querySelectorAll("#accountsList .list-item");
    const transactions = document.querySelectorAll("#recentTx .list-item");

    [...accounts, ...transactions].forEach((item) => {
      const text = item.textContent.toLowerCase();
      item.style.display = text.includes(query) ? "" : "none";
    });
  });
}

// =============================
// 🔔 TOAST MESSAGES
// =============================
function showToast(message) {
  const toast = document.getElementById("toast");
  toast.textContent = message;
  toast.classList.remove("hidden");
  setTimeout(() => toast.classList.add("hidden"), 3000);
}
