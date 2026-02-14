# financial-tracker-AP
A modern, dark-themed financial dashboard that lets users track expenses by category, manage a separate savings goal, and visualize spending with interactive charts. Built with a Java Spring Boot backend and a responsive HTML/CSS/JavaScript frontend, it provides a clean and intuitive interface for personal finance management.
## 🚀 Features

- Dark glass neon-themed UI  
- Add / Edit / Delete transactions  
- Savings goal tracker (independent of expenses)  
- Category spending distribution (pie chart)  
- Responsive and interactive forms  
- Real-time chart updates  



## 🛠️ Tech Stack

- **Frontend**: HTML, CSS, JavaScript, Chart.js  
- **Backend**: Java Spring Boot  
- **Database**: H2 (in-memory, can switch to MySQL/PostgreSQL)  
- **Build Tool**: Maven  
- **Java Version**: 17  



## 🔗 Architecture

Frontend (HTML/CSS/JS) <----> Backend (Java Spring Boot) <----> Database (H2)


- **Frontend**: Handles user interface, forms, and charts. Sends requests to the backend.  
- **Backend**: Handles API endpoints, business logic, and interacts with the database.  
- **Database**: Stores transactions and savings goals. Backend reads/writes data here.



## 📦 Installation & Running Locally

1. **Clone the repository**
```bash
git clone <your-repo-url>
cd financialtracker
Build the backend

mvn clean install
Run the Spring Boot application

mvn spring-boot:run
Backend starts at http://localhost:8080.

Open the frontend
Open index.html in a browser.

📊 Usage
Set your savings goal. Savings progress is tracked independently.

Add transactions with amount, category, description, and date.

View category distribution in a pie chart.

Transactions do not affect savings.

🔗 API Endpoints
Method	Endpoint	Description
GET	/transactions	Fetch all transactions
GET	/transactions/{id}	Fetch transaction by ID
POST	/transactions	Add a new transaction
PUT	/transactions/{id}	Update transaction
DELETE	/transactions/{id}	Delete transaction
