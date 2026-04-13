🤖 CodeSense AI
An AI-powered code assistant built with Spring Boot and Groq API, capable of answering coding questions using the LLaMA 3.3 70B language model.
---
🛠️ Tech Stack
Technology	Purpose
Java 17	Programming Language
Spring Boot 3.2.5	Backend Framework
Thymeleaf	Frontend Templating
OkHttp 4.12.0	HTTP Client for API calls
Groq API (LLaMA 3.3 70B)	AI Language Model
Maven	Build Tool
---
📁 Project Structure
```
codesense-ai/
│
├── src/
│   └── main/
│       ├── java/org/example/
│       │   ├── RagService.java       ← Handles Groq API calls
│       │   └── ...
│       └── resources/
│           └── templates/            ← Thymeleaf HTML pages
│
├── pom.xml                           ← Maven dependencies
├── .gitignore                        ← Git ignored files
└── README.md
```
---
⚙️ Prerequisites
Make sure you have the following installed:
Java 17 or higher
Maven 3.6+
Groq API Key → Get one free at console.groq.com
---
🔐 Setup API Key (Important!)
Never hardcode your API key in the code. Use an environment variable instead.
Windows (Command Prompt - Run as Administrator):
```bash
setx GROQ_API_KEY "your_groq_api_key_here"
```
Mac / Linux:
```bash
export GROQ_API_KEY="your_groq_api_key_here"
```
> ⚠️ After running `setx` on Windows, **close and reopen** your terminal for it to take effect.
Verify it's set:
```bash
# Windows
echo %GROQ_API_KEY%

# Mac/Linux
echo $GROQ_API_KEY
```
---
🚀 How to Run
Step 1 — Clone the Repository
```bash
git clone https://github.com/nithyasri-2006/codesense-ai.git
cd codesense-ai
```
Step 2 — Set your API Key
(Follow the steps above)
Step 3 — Build and Run
```bash
mvn spring-boot:run
```
Step 4 — Open in Browser
```
http://localhost:8080
```
---
🔒 Security
API keys are never hardcoded in the source code
The `.gitignore` file excludes all IDE files, build artifacts, and sensitive config
API key is read securely using:
```java
String apiKey = System.getenv("GROQ_API_KEY");
```
---
📦 Dependencies
```xml
<!-- Spring Boot Web -->
<dependency>spring-boot-starter-web</dependency>

<!-- Thymeleaf (Frontend) -->
<dependency>spring-boot-starter-thymeleaf</dependency>

<!-- OkHttp (API calls) -->
<dependency>okhttp 4.12.0</dependency>

<!-- JSON Parsing -->
<dependency>json 20231013</dependency>
```
---
🤝 Contributing
Fork the repository
Create a new branch: `git checkout -b feature/your-feature`
Commit your changes: `git commit -m "Add your feature"`
Push to the branch: `git push origin feature/your-feature`
Open a Pull Request
---
📄 License
This project is open source and available under the MIT License.
---
👩‍💻 Author
Nithyasri — @nithyasri-2006
