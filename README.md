# Resume Site

## About

A full-stack resume web application built with **Java 21, Spring Boot, Spring Data JPA, PostgreSQL/H2, and Docker** on the backend, and **React, TypeScript, and Vite** on the frontend.

Each section of the site fetches its data independently from the Spring Boot REST API:

| Endpoint | Section |
| --- | --- |
| `GET /api/profile` | Header, summary, and contact info |
| `GET /api/experience` | Work experience and bullet points |
| `GET /api/skills` | Technical skill categories |
| `GET /api/projects` | Technical projects and homelab |
| `GET /api/education` | Education history |
| `GET /api/links` | Social links (`/links` page) |
| `GET /actuator/health` | Container healthcheck endpoint |

## Local Development

1. **Start the backend** (uses an auto-seeded in-memory H2 database by default on port `8081`):
   ```bash
   ./mvnw spring-boot:run
   ```
2. **Start the frontend** (Vite proxies `/api` requests to `http://localhost:8081`):
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

## Deploying Backend on a Home Server (Docker)

1. Copy `.env.example` to `.env` and set a strong `POSTGRES_PASSWORD` (and adjust `CORS_ALLOWED_ORIGINS` if needed):
   ```bash
   cp .env.example .env
   ```
2. Build and start PostgreSQL + the Spring Boot API container:
   ```bash
   docker compose up -d --build
   ```
3. Verify the API is healthy:
   ```bash
   curl http://localhost:8081/actuator/health
   curl http://localhost:8081/api/profile
   ```
   On first startup, `ResumeDataSeeder` populates PostgreSQL automatically (idempotently, so subsequent restarts preserve your database changes).

## Connecting Cloudflare Pages + `resumesite-data.skylerlink.com`

1. **Expose the backend over HTTPS at `https://resumesite-data.skylerlink.com`**:
   - **Recommended — Cloudflare Tunnel (`cloudflared`)**: Route `resumesite-data.skylerlink.com` directly to `http://localhost:8081` (or `http://resumesite-backend:8081` on the same Docker network). No router port forwarding, automatic HTTPS, and your home IP stays hidden.
   - **Alternative — DNS A/AAAA + Reverse Proxy**: Point a proxied Cloudflare DNS record for `resumesite-data.skylerlink.com` at your home IP and terminate TLS with Caddy/Nginx/Traefik forwarding to port `8081`.
2. **Point Cloudflare Pages to the backend**:
   - In your Cloudflare Pages project settings → **Settings → Environment variables**, add:
     ```
     VITE_API_BASE_URL=https://resumesite-data.skylerlink.com
     ```
   - Trigger a new Cloudflare Pages deployment so Vite bakes the API URL into the build.

## Resume

### Skyler Link

Software Engineer · Columbus, Ohio  
[skylerlink96@gmail.com](mailto:skylerlink96@gmail.com) · (614) 558-3637 · [LinkedIn](https://www.linkedin.com/in/skylerlink)

Full-stack software engineer with 4+ years of experience building enterprise web applications. Experienced with Java and Spring Boot, React, CI/CD, and containerized environments.

### Experience

**Software Engineer — JPMorganChase** · Polaris, Ohio  
*October 2025–Present*

- Build and maintain enterprise workflow applications with Groovy and React.
- Develop frontend and backend solutions using Java, TypeScript, and PostgreSQL.
- Work with Jenkins/Jules CI/CD, AWS, Kubernetes, Camunda 7, Grafana, Spock, Ignite, and H2.
- Use Jira and GitHub for project documentation and version control.

**Software Engineer — Vargo Solutions** · Dublin, Ohio  
*March 2022–October 2025*

- Developed and maintained RESTful web applications in an Agile environment.
- Built documented web solutions using Java, HTML, CSS, and JavaScript.
- Worked with Handlebars, Lombok, MUI, Recharts, Thymeleaf, SCSS, Ajax, Git, NPM, and Node.js.
- Used Jira and Gitea; troubleshot issues across browsers and devices.

**IT Help Desk Analyst — Chipotle Mexican Grill** · Columbus, Ohio  
*August 2020–February 2022*

- Supported restaurant and corporate technology users.
- Resolved store network issues with managers, ISP technicians, and internal teams.
- Worked with ServiceNow, CloudGenix SD-WAN, Cisco switches, Cradlepoint WWAN devices, and wireless access points.

### Skills

- **Languages:** Java, JavaScript, TypeScript, HTML/CSS, Python, Bash
- **Frameworks:** Spring Boot, React, MUI, Camunda 7
- **Infrastructure and tools:** AWS, Kubernetes, Docker, Jenkins/Jules, Git/GitHub, Jira
- **Databases:** PostgreSQL, MySQL, H2

### Projects

- **ResumeSite:** This full-stack resume website, built with Java, Spring Boot, Maven, React, TypeScript, and Vite.
- **GitHub projects:** [github.com/skylerlink](https://github.com/skylerlink/) — TextWordle (Python), interview-app (Java and JavaScript), and OLISApp (Java and H2).
- **Personal homelab:** Runs Docker containers on Ubuntu Linux servers; documents setups, deploys automation with Bash and YAML, and writes REST API data-extraction scripts.

### Education

**B.S. in Computer Science** — Capital University, Bexley, Ohio  
*2014–2018*
