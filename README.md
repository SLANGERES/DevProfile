# 🚀 Developer Showcase Platform  
*A platform where backend developers can showcase their projects, system designs, APIs, and technical expertise.*

## 📌 Overview  
The **Developer Showcase Platform** allows backend developers to create a professional portfolio showcasing:  
- Projects  
- System Design Diagrams  
- API Documentation  
- Tech Stack  
- GitHub Integrations  

Users can also generate a **public sharable profile URL**, which can be sent to **recruiters or hiring managers**.

This platform uses **Spring Boot** as the backend and supports features like authentication, project management, comments, likes, stars, public profiles, and advanced search.

---

# ✨ Features

### 👤 Developer Profile  
- Add bio, social links (GitHub, LinkedIn)  
- Upload profile image (stored in **AWS S3**)  
- Add tech stack tags (Spring Boot, Kafka, Go, AWS, etc.)  
- Auto-fetch GitHub repos (optional)  
- **Public Profile Link** → example:  
  ```
  https://devshowcase.io/u/karan
  ```
  Ideal for **recruiters**.

---

### 💻 Project Showcase  
Developers can display:  
- Title, description  
- Tech stack used  
- GitHub repo link  
- Live URL  
- Tags (microservices, REST API, gRPC, Kafka)  
- Architecture diagram (PNG/JPG uploaded to **AWS S3**)  
- API documentation (Swagger/OpenAPI JSON)  
- Likes, views, comments  
- Follower interactions

---

### 🧾 API Documentation  
- Upload Swagger/OpenAPI JSON  
- Auto-generate interactive documentation  
- Or manually list endpoints  
- Import endpoints & schemas easily

---

### 🧱 System Design Section  
Developers can upload:  
- Architecture diagrams (stored in **AWS S3**)  
- Detailed markdown explaining design decisions  
- DB schema, caching strategy, scaling plan  

---

### 🌟 Community Interaction  
- Star/bookmark projects  
- Comment and discuss  
- Follow other developers  

---

### 🔍 Discovery  
- Filter projects by tech stack  
- Sort by trending, most viewed, most recent  
- Redis caching for trending projects

---

# 🏗️ Architecture  

### 🔧 Backend  
- Spring Boot  
- Spring Security (JWT-based)  
- Spring Data JPA (PostgreSQL)  
- Redis for caching trending data  
- AWS S3 for file storage  
- Flyway for migrations  
- Swagger for API documentation  

### 🎨 Frontend  
- React / Next.js  
- Tailwind CSS  
- Markdown Editor  
- Analytics charts  

### 🗄 Storage  
- PostgreSQL (Main DB)  
- AWS S3 (Images + diagrams)  

---

# 📁 Backend Directory Structure  

```
com.devshowcase
├── config/
│   ├── SecurityConfig.java
│   ├── SwaggerConfig.java
├── controller/
│   ├── AuthController.java
│   ├── UserController.java
│   ├── ProjectController.java
│   ├── CommentController.java
├── dto/
│   ├── auth/
│   ├── user/
│   ├── project/
│   ├── comments/
│   └── analytics/
├── entity/
│   ├── User.java
│   ├── Project.java
│   ├── Comment.java
│   ├── Star.java
├── repository/
├── service/
├── util/
│   └── S3UploadService.java
└── DevShowcaseApplication.java
```

---

# 📦 AWS S3 Integration  

This project uploads and stores the following in **Amazon S3**:  
- ✔️ Profile Images  
- ✔️ Project Architecture Diagrams  
- ✔️ API Documentation Files (optional)  

The `S3UploadService` handles:  
- File validation  
- Unique file names  
- Secure uploads  
- Returning public URLs stored in database  

---

# 🔐 Authentication  

- JWT-based authentication  
- Bcrypt password hashing  
- Role-based access  
- Secure file upload validation  

---

# 🧪 API Endpoints  

### 🔹 Auth  
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/signup` | Register |
| POST | `/api/auth/login` | Login |
| GET | `/api/auth/me` | Current user |

### 🔹 Users  
| Method | Endpoint |
|--------|----------|
| GET | `/api/users/{id}` |
| PUT | `/api/users/{id}` |
| GET | `/api/users/{id}/projects` |

### 🔹 Projects  
| Method | Endpoint |
|--------|----------|
| POST | `/api/projects` |
| GET | `/api/projects` |
| GET | `/api/projects/{id}` |
| PUT | `/api/projects/{id}` |
| DELETE | `/api/projects/{id}` |
| POST | `/api/projects/{id}/star` |
| GET | `/api/projects/{id}/analytics` |
| GET | `/api/projects/trending` |

### 🔹 Comments  
| Method | Endpoint |
|--------|----------|
| POST | `/api/projects/{id}/comments` |
| GET | `/api/projects/{id}/comments` |

---

# 🌐 Public Profile URL  

Each user gets a **public sharable URL** for recruiters, like:  

```
https://devshowcase.io/u/<username>
```

This makes it easy for hiring managers to quickly see:  
- Projects  
- Tech stack  
- Architecture diagrams  
- System design writeups  
- API documentation  

---

# 🚀 Running the Backend  

### Clone  
```
git clone https://github.com/<your-username>/dev-showcase.git
cd dev-showcase
```

### Environment  
```
AWS_ACCESS_KEY=
AWS_SECRET_KEY=
AWS_S3_BUCKET=
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
JWT_SECRET=
```

### Start Server  
```
./mvnw spring-boot:run
```

---

# 🌐 Deployment  

- **Backend:** AWS ECS / Railway / Render  
- **Frontend:** Vercel / Netlify  
- **Database:** AWS RDS  
- **Storage:** AWS S3  
- **CI/CD:** GitHub Actions  

---

# 🚀 Future Improvements  

- Project Collections  
- Pinned Projects  
- Hiring Dashboard  
- API Playground  
- Repo Ownership Verification  

---

# 🤝 Contributing  
Pull requests welcome!

---

# 📄 License  
MIT License.
