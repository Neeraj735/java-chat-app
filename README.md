# 💬 Java Chatting Application

This is a simple peer-to-peer chat application built using **Java Socket Programming** and **Swing GUI**. It consists of two components:

- 🖧 **Server**: Listens for incoming connections and relays messages  
- 💻 **Client**: Provides a graphical interface for sending and receiving messages

---

## 🚀 Features

- Real-time messaging between client and server  
- Stylish GUI using Java Swing  
- Timestamped messages with alignment  
- Graceful exit and responsive layout  
- Easy to extend for multiple clients

---

## 🛠️ Technologies Used

- Java SE (Socket, ServerSocket, I/O Streams)  
- Java Swing & AWT (GUI components, event handling)  
- Multithreading (for future scalability)  
- Custom icons and layout styling

---

## 📦 Project Structure

```plaintext
ChatApplication/
├── src/
│   └── chatting/
│       └── application/
│           ├── client.java
│           └── server.java
├── icons/
│   ├── 3.png
│   ├── video.png
│   ├── phone.png
│   ├── 3icon.png
│   └── profile.png



> Ensure all icon paths are correct and accessible from your project directory.

---

## 🧑‍💻 How to Run

### 1️⃣ Start the Server

```bash
javac server.java
java server

---

> Listens on 127.0.0.1:60001
> Displays incoming messages in the console

---

javac client.java
java client

>Opens a GUI window
>Connects to the server and enables chat


## 📷 Screenshot

![Chat Client Screenshot](images/chat_screenshot.png)

## 👤 Author

**Neeraj**
A hands-on Java enthusiast exploring real-world applications through mini projects and socket programming.
