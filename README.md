# 🏧 AFRIBAK ATM Simulator

A simple ATM simulator built in Java as a beginner learning project. This program simulates basic banking operations through a console/terminal interface.

> ⚠️ **Note:** I am still learning Java and this is one of my first projects. The code may not follow all best practices, but it works and I'm improving it as I learn more!

---

## 💡 What It Does

This program simulates an ATM machine where a user can:

- 🔐 Log in using a PIN
- 💰 Check their account balance
- 🏧 Withdraw money
- 📤 Send cash to someone
- 📥 Deposit money

- 🚪 Log out

---

## 🛠️ Built With

- **Java** — the only language used
- **Scanner** — to take input from the user
- **ArrayList** — to store transaction history
- **No external libraries** — just pure Java!

---

## 🚀 How To Run It

### Requirements
- Java installed on your computer (Java 8 or higher)
- An IDE like **IntelliJ IDEA** or **Eclipse** (or just a terminal)

### Steps

1. Clone or download this repository
```
git clone https://github.com/Nuni0927/afribak-atm.git
```

2. Open the project in your IDE

3. Run `Main.java`

4. When prompted, enter the PIN:
```
PIN: 9090
```

5. Use the menu to navigate!

---

## 📋 Menu Options

```
***Menu***
1. Check Balance
2. Withdraw
3. Send Cash
4. Deposit
6. Exit


---

## 📸 Example Output

```
**********
Welcome to AFRIBAK
**********
Enter PIN: 9090
PIN correct. Access granted
**********

***Menu***
1. Check Balance
2. Withdraw
3. Send Cash
4. Deposit
5. View Statement
6. Exit
Choose an option: 1
Your balance is: R900.32
```

---

## 🧠 What I Learned Building This

- How to use `while` loops to keep a program running
- How to use `switch` statements for menus
- How to use `if/else` for logic like checking funds
- How to use `ArrayList` to store and display data
- How to take user input with `Scanner`
- How nested menus work (a menu inside a menu)

---

## 🔮 Future Improvements

Things I want to add as I keep learning:

- [ ] PIN retry limit (lock after 3 wrong attempts)
- [ ] Multiple user accounts
- [ ] Connect to a MySQL database
- [ ] Save transaction history to a file
- [ ] Better money formatting (e.g. R900.32 instead of R900.3199999)

---

## 👤 Author

**Nuni0927**
- GitHub: [@Nuni0927](https://github.com/Nuni0927)

---

## 📌 Disclaimer

This is a learning project and is not intended for real banking use. The PIN is hardcoded and there is no real security — it's just for practice! 😄
