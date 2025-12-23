# 🛡️ Cryptography Utility System (Java)

A modular, object-oriented command-line utility for encrypting and decrypting messages using various classical and modern cryptographic algorithms.

## 🚀 Features

This project implements eight distinct encryption methods, categorized into substitution, transposition, and asymmetric ciphers:

1. **Caesar Cipher:** A simple substitution cipher that shifts characters by a fixed numeric value.
2. **Monoalphabetic Cipher:** Substitutes each letter of the alphabet with a corresponding letter from a shuffled 26-character key.
3. **Polyalphabetic (Vigenère) Cipher:** Uses a keyword to apply a series of different Caesar shifts throughout the message.
4. **One-Time Pad (OTP):** An unbreakable cipher (when used correctly) where the key is at least as long as the message and used only once.
5. **Playfair Cipher:** A bigram substitution cipher that encrypts pairs of letters using a  grid.
6. **Rail Fence Cipher:** A transposition cipher that writes the message in a zigzag pattern across multiple "rails."
7. **Columnar Transposition:** Shuffles the order of letters by writing them in a grid and reading them column-by-column based on a keyword.
8. **RSA (Asymmetric):** A modern algorithm using a Public Key for encryption and a Private Key for decryption, based on the mathematical properties of large prime numbers.

## 🛠️ Project Structure

The project follows a "Flat Structure" for ease of compilation in a terminal environment:

* `Cipher.java`: The core interface defining the contract for all encryption methods.
* `MainApp.java`: The entry point containing the user menu and logic to handle I/O.
* `[CipherName]Cipher.java`: Individual implementation files for each algorithm.

## 💻 How to Run

### Prerequisites

* Java Development Kit (JDK) 8 or higher installed.

### Installation & Execution

1. Download or clone the project files into a folder (e.g., `crypto-system`).
2. Open your terminal or PowerShell and navigate to that folder.
3. Compile all files:
```powershell
javac *.java

```


4. Run the application:
```powershell
java MainApp

```



## 📝 Usage Examples

| Cipher | Sample Key | Input |
| --- | --- | --- |
| **Caesar** | `3` | `HELLO` -> `KHOOR` |
| **One-Time Pad** | `XMCKLOP` | `SECRET` -> `PBYLFH` |
| **RSA** | `7, 527` (e, n) | `A` -> `Encrypted BigInt` |

> **Note on RSA:** The modulus () must be numerically larger than the character value you are encrypting. For standard ASCII characters, use a modulus larger than 255.

## 🚧 Roadmap

* **Version 1.0 (Current):** Command Line Interface (CLI) implementation.
* **Version 2.0 (Next):** Graphical User Interface (GUI) using Java Swing or JavaFX.
* **Version 3.0:** Support for file encryption (`.txt`, `.pdf`, etc.).

---
[Author](https://github.com/Dhawanharan)