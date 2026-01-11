![Java](https://img.shields.io/badge/Java-17+-007396?style=for-the-badge&logo=java&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Principles-blue?style=for-the-badge)
![Console](https://img.shields.io/badge/Console-App-success?style=for-the-badge)

A clean, menu-driven **console-based Banking System** built entirely with **Core Java** (no frameworks).  
Perfect first/mid-level project to demonstrate solid understanding of:

- Object-Oriented Programming (OOP)
- Exception handling & input validation
- Collections (ArrayList)
- Encapsulation & proper class design

## ✨ Project Highlights

| Feature                     | Status     | What it demonstrates                          |
|-----------------------------|------------|-----------------------------------------------|
| Create Account              | ✓ Complete | Constructors, encapsulation                   |
| Deposit / Withdraw          | ✓ Complete | Input validation, business logic              |
| Money Transfer              | ✓ Complete | Object interaction between accounts           |
| Transaction History         | ✓ Complete | Collections (List), immutability concepts     |
| Robust Error Handling       | ✓ Strong   | Proper use of conditions & user-friendly msgs |
| Clean Menu Interface        | ✓ Complete | Loop + switch + Scanner best practices        |

## 🎯 Why This Project Matters (Significance)

### Key Learning Outcomes & Significance

1. **Strong OOP Foundation**  
   - Proper class separation (`Account`, `Transaction`, `Bank`, `BankingApp`)  
   - Encapsulation (private fields + public controlled methods)  
   - Reusability & maintainability through good design

2. **Realistic Error Handling** (Very Important!)  
   - Checks for negative amounts  
   - Insufficient balance protection  
   - Null account checks  
   - Graceful user messages instead of crashes  
   → Shows you understand how to write **production-ready** code even in console apps

3. **Collections in Action**  
   - Using `ArrayList<Transaction>` for history  
   - Iteration, adding records in correct order  
   - Understanding reference types vs primitives

4. **Clean Code & Structure**  
   - Separate concerns (business logic vs UI)  
   - Meaningful method names  
   - Consistent formatting & comments

5. **First Step Toward Real Systems**  
   This structure is very similar to how small banking/finance apps start before moving to databases & Spring.

## 🚀 Technologies Used

- Java 17+ (JDK)
- Pure Core Java (no Spring, no Maven/Gradle, no external libs)
- `java.util` package only (Scanner, ArrayList, Date)

## 🖥️ How to Run

```bash
# 1. Clone the repository
git clone https://github.com/yourusername/BankingSystem.git

# 2. Open in IntelliJ IDEA (or any Java IDE)

# 3. Run the main class
Right-click → Run 'BankingApp.main()'
📸 Screenshots
1. Main Menu
<img width="350" height="202" alt="Screenshot 2026-01-11 at 6 42 18 PM" src="https://github.com/user-attachments/assets/472ab9cc-7960-47dd-8119-4bda933a07ad" />

2. Creating an account
<img width="370" height="183" alt="Screenshot 2026-01-11 at 6 43 40 PM" src="https://github.com/user-attachments/assets/76626f3a-7852-4ac7-8a41-26ff16dd1c41" />
3. Doing a transfer
<img width="360" height="195" alt="Screenshot 2026-01-11 at 6 46 03 PM" src="https://github.com/user-attachments/assets/ded2b1c2-9749-4317-abb0-1ebe1df6fdc5" />

4. Transaction history view
<img width="814" height="184" alt="Screenshot 2026-01-11 at 6 46 48 PM" src="https://github.com/user-attachments/assets/c856fd67-7314-4baa-86d9-74c67d814b50" />

👨‍💻 Created As Learning Project
Built while learning Core Java fundamentals from JSpiders notes (Jan 2026).
Special focus on:

Tokens, Keywords, Identifiers
OOP concepts
Exception safety & user experience

Feel free to fork, improve, or use as reference!
Happy Coding! ☕
