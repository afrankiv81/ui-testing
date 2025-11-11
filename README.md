# SE333 – Assignment 5 – UI Testing (6%)

### Author
**[Your Name]**

### GitHub Repository
[🔗 GitHub Repository Link Here](https://github.com/yourusername/ui-testing)

---

## 🧩 Project Overview

This assignment demonstrates UI testing using **Playwright for Java** with **JUnit 5**, exploring two approaches:

1. **playwrightTraditional** – Manually engineered test code (human-written).  
2. **playwrightLLM** – Test code generated or guided by a Large Language Model (LLM) such as ChatGPT, then refined by the developer.

Both test classes target the [DePaul Bookstore website](https://depaul.bncollege.com/).

---

## 🧪 How to Run the Tests Locally

```powershell
# In the root project folder (where pom.xml lives)
$env:PWDEBUG=1
mvn test