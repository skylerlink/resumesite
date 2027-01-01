# Resume Site

## About

A full-stack resume web application built to showcase end-to-end software engineering skills across frontend, backend, database persistence, and containerized self-hosting.

## Architecture

- **Frontend:** React, TypeScript, and Vite hosted on **Cloudflare Pages**. Each resume section fetches its data independently from the backend API with per-section loading and retry handling.
- **Backend:** Java 21, Spring Boot, and Spring Data JPA exposing RESTful endpoints with configurable CORS and Spring Boot Actuator health monitoring.
- **Database:** PostgreSQL in production (with H2 for automated tests and lightweight runs), backed by JPA entities and an idempotent startup data seeder.
- **Infrastructure:** Containerized with a multi-stage Docker build and Docker Compose, self-hosted on a personal Linux home server and exposed via Cloudflare (`resumesite-data.skylerlink.com`).

### API Endpoints

| Endpoint | Section |
| --- | --- |
| `GET /api/profile` | Header, summary, and contact info |
| `GET /api/experience` | Work experience and bullet points |
| `GET /api/skills` | Technical skill categories |
| `GET /api/projects` | Technical projects and homelab |
| `GET /api/education` | Education history |
| `GET /api/links` | Social links (`/links` page) |
| `GET /actuator/health` | Service healthcheck |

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
