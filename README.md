💱 Currency Converter | Java REST API Integration








🌍 About the Project

A Java console application that performs real-time currency conversion using an external exchange rate API.

The application consumes RESTful services, parses JSON responses, and provides an interactive console menu for user input.

This project demonstrates:

REST API integration

JSON parsing with Gson

Layered architecture

Exception handling

Environment variable security

Clean and maintainable code structure

🎯 Key Features

✔ Real-time currency conversion  
✔ Interactive console-based menu  
✔ Conversion history tracking  
✔ Date and time logging (java.time)  
✔ Input validation  
✔ Robust error handling  
✔ Modular architecture  

🛠 Tech Stack
<p align="left"> <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg" width="50"/> <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/git/git-original.svg" width="50"/> <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/github/github-original.svg" width="50"/> </p>

Java 11+  

java.net.http.HttpClient  

Gson  

java.time  

Git & GitHub  

🧱 Project Architecture
src  
├── model  
│   └── Conversion.java  
├── service  
│   ├── ApiService.java  
│   └── HistoryService.java  
└── Principal.java  
🔹 model  

Represents the conversion data structure.  

🔹 service  

Handles:  

External API communication  

Conversion history management  

🔹 Principal  

Controls application flow and user interaction.  

🌐 API Integration  

The application consumes exchange rate data from:  

🔗 https://www.exchangerate-api.com/

HTTP requests are performed using HttpClient, configured via HttpRequest and processed through HttpResponse.  

🔐 Security

The API key is not stored in the source code.

It is loaded securely via environment variable:

API_KEY

Accessed in Java using:  

System.getenv("API_KEY");  

▶ How to Run    

1️⃣ Clone the repository  
git clone https://github.com/CharleneCosta85/Conversor.git  

2️⃣ Configure environment variable  

Windows:

Create a new environment variable:

API_KEY

Paste your API key as the value.

3️⃣ Run

Execute:

Principal.java  

🛡 Error Handling  

The system handles:  

Missing API key  

HTTP request failures  

Invalid API responses  

Unsupported currencies  

Invalid user input  

🔮 Future Improvements  

File-based history persistence  

Graphical User Interface (GUI)  

Unit testing (JUnit)  

Maven project structure  

Docker containerization  


👩‍💻 Author

Charlene Costa  

Java Developer | REST API Integration | Backend Foundations  

Educational project focused on modern Java development and API consumption.
