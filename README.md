# Hotel Management: React + Spring Boot + MySQL

Full-stack hotel menu manager (login, register, admin menu CRUD), set up for deployment on Vercel (frontend), Render (backend) and a hosted MySQL database.

```
hotel-management-app/
├── backend/     Spring Boot (Java 21, Maven, JPA, MySQL, JWT security, Dockerfile)
└── frontend/    React 19 + Vite
```

## API

| Method | Path | Access |
|---|---|---|
| GET | /api/health | public |
| POST | /api/auth/register | public (creates a CUSTOMER) |
| POST | /api/auth/login | public (returns token, username, role) |
| GET | /api/menus, /api/menus/{id} | logged-in users |
| POST / PUT / DELETE | /api/menus | ADMIN only |

## Run locally

Needs Java 17+, Node 20+, and MySQL on localhost:3306.

```bash
# Terminal 1: backend on http://localhost:8080
cd backend
./mvnw spring-boot:run       # Windows: mvnw.cmd spring-boot:run
                             # uses root/root by default; override with DB_USERNAME / DB_PASSWORD

# Terminal 2: frontend on http://localhost:5173
cd frontend
cp .env.example .env         # Windows: copy .env.example .env
npm install
npm run dev
```

Default admin login: `admin` / `admin123` (set ADMIN_PASSWORD to change it).

## Environment variables

Backend (set on Render):

| Variable | Example |
|---|---|
| DB_URL | `jdbc:mysql://<host>:4000/hoteldb?sslMode=VERIFY_IDENTITY` |
| DB_USERNAME | `abc123.root` |
| DB_PASSWORD | your database password |
| JWT_SECRET | a long random string (32+ characters) |
| ADMIN_PASSWORD | password for the `admin` account |
| FRONTEND_URL | `https://your-app.vercel.app` |

Frontend (set on Vercel):

| Variable | Example |
|---|---|
| VITE_API_URL | `https://your-backend.onrender.com` |

## Deploy steps

1. Create a hosted MySQL database and copy its host, username and password.
2. Backend on Render: New > Web Service, root directory `backend`, runtime Docker, add the backend variables above.
3. Frontend on Vercel: root directory `frontend`, framework Vite, add `VITE_API_URL` with the Render URL.
4. Set `FRONTEND_URL` on Render to the Vercel URL and redeploy the backend.
5. Open `<render-url>/api/health`. It should return `{"status":"UP"}`.
