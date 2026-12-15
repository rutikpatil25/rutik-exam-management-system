# Online Examination System (Advanced Java Mini Project)

Java · JSP & Servlets · JDBC · MySQL · HTML/CSS · Bootstrap 5 · Session Management · MVC

## Setup
1. **Database:** `mysql -u root -p < sql/schema.sql`
2. **DB credentials:** defaults are `root` / `root` on `localhost:3306`. Override with env vars
   `DB_URL`, `DB_USER`, `DB_PASSWORD` (or edit `util/DBConnection.java`).
3. **Build:** `mvn clean package` (JDK 17+) -> `target/online-exam-system.war`
4. **Deploy** the WAR to **Apache Tomcat 10.1+** (Jakarta namespace) and open
   `http://localhost:8080/online-exam-system/`

## Logins
- Admin: `admin@exam.com` / `admin123` (change it)
- Students: use the Register page

## Architecture (MVC)
| Layer | Package / folder | Role |
|---|---|---|
| Model | `com.exam.model` | User, Question, Result, AnswerReview |
| DAO / JDBC | `com.exam.dao`, `com.exam.util` | PreparedStatement queries; transaction when saving a result |
| Controller | `com.exam.controller` | AuthServlet, AdminServlet, ExamServlet |
| Security | `com.exam.filter.AuthFilter` | Session + role check for `/admin/*`, `/student/*` |
| View | `WEB-INF/views/*.jsp` | JSTL + Bootstrap; not reachable directly by URL |

## Requirement mapping
1. Admin login -> AuthServlet + AuthFilter (role ADMIN)
2. Manage questions -> AdminServlet (`/admin/questions`)
3. Student registration/login -> AuthServlet
4. Take exam (MCQ) -> ExamServlet `/student/exam` with countdown timer
5. Result calculation -> ExamServlet `/student/submit`
6. Result display -> `/student/result` shows score, % and correct answers
7. Database -> `sql/schema.sql` (users, questions, results, result_answers)
