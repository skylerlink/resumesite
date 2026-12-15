import { useState } from 'react'
import { Menu, Moon, Sun, X } from 'lucide-react'
import { NavLink, Route, Routes } from 'react-router'
import './App.css'

const experience = [
  {
    company: 'JPMorganChase',
    location: 'Polaris, OH',
    role: 'Software Engineer',
    dates: 'Oct. 2025 – Present',
    bullets: [
      'Engineered and maintained enterprise workflow applications using Groovy and React, automating core business processes and ensuring high availability across sprint cycles.',
      'Architected scalable frontend and backend solutions utilizing Java, TypeScript, and PostgreSQL, adhering to strict enterprise security and documentation standards.',
      'Used Jira for documentation and GitHub for version control.',
      'Applied DevOps practices with Jenkins/Jules CI/CD, AWS, and Kubernetes container management.',
      'Additional technologies: JSON, Camunda 7, Grafana, Spock, PostgreSQL, Ignite cache, and H2.',
    ],
  },
  {
    company: 'Vargo Solutions',
    location: 'Dublin, OH',
    role: 'Software Engineer',
    dates: 'Mar. 2022 – Oct. 2025',
    bullets: [
      'Developed and maintained RESTful web applications in an Agile environment.',
      'Engineered clean, efficient, and well-documented solutions in Java, HTML, CSS, and JavaScript.',
      'Used Jira for documentation and Gitea for version control.',
      'Debugged and troubleshot issues across browsers and devices.',
      'Additional technologies: Handlebars, Lombok, MUI, Recharts, Thymeleaf, SCSS, Ajax, VS Code, IntelliJ IDEA, Git, NPM, and Node.js.',
    ],
  },
  {
    company: 'Chipotle Mexican Grill',
    location: 'Columbus, OH',
    role: 'IT Help Desk Analyst',
    dates: 'Aug. 2020 – Feb. 2022',
    bullets: [
      'Operated as the first point of contact for restaurant and corporate technology needs.',
      'Worked with store managers and corporate users to resolve store network issues.',
      'Partnered with ISP technicians and internal teams to resolve network errors.',
      'Technologies: ServiceNow, CloudGenix SD-WAN, Cisco switches, Cradlepoint WWAN devices, and WAPs.',
    ],
  },
]

const skills = [
  ['Languages', 'Java, JavaScript, TypeScript, HTML/CSS, Python, Bash'],
  ['Frameworks', 'Spring Boot, React, MUI, Camunda 7'],
  ['Infrastructure & Tools', 'AWS, Kubernetes, Docker, Jenkins/Jules, Git/GitHub, Jira'],
  ['Databases', 'PostgreSQL, MySQL, H2'],
]

function ResumePage() {
  return (
    <main className="resume">
      <header className="intro" id="top">
        <div>
          <p className="eyebrow">Software Engineer</p>
          <h1>Skyler Link</h1>
          <p className="summary">
            Adaptive Full-Stack Software Engineer with years of experience
            building highly available enterprise web applications. Proficient
            in Java (Spring Boot) and React, with a strong background in Agile
            CI/CD deployments and containerized environments.
          </p>
        </div>
        <address className="contact">
          <a href="tel:+16145583637">(614) 558-3637</a>
          <a href="mailto:skylerlink96@gmail.com">skylerlink96@gmail.com</a>
          <span>Columbus, Ohio</span>
        </address>
      </header>

      <section className="section" id="experience">
        <h2>Experience</h2>
        {experience.map((job) => (
          <article className="job" key={job.company}>
            <div className="job-heading">
              <div>
                <h3>{job.role}</h3>
                <p className="company">{job.company} <span>·</span> {job.location}</p>
              </div>
              <p className="dates">{job.dates}</p>
            </div>
            <ul>
              {job.bullets.map((bullet) => <li key={bullet}>{bullet}</li>)}
            </ul>
          </article>
        ))}
      </section>

      <section className="section" id="skills">
        <h2>Technical Skills</h2>
        <dl className="skills">
          {skills.map(([category, items]) => (
            <div className="skill" key={category}>
              <dt>{category}</dt>
              <dd>{items}</dd>
            </div>
          ))}
        </dl>
      </section>

      <section className="section" id="projects">
        <h2>Technical Projects</h2>
        <div className="projects">
          <article>
            <h3>GitHub Projects</h3>
            <p><a href="https://github.com/skylerlink/">github.com/skylerlink</a></p>
            <ul>
              <li><strong>TextWordle</strong> — Text-based version of Wordle written in Python.</li>
              <li><strong>interview-app</strong> — Java and JavaScript project for a Vargo Solutions interview.</li>
              <li><strong>OLISApp</strong> — Java web application with an H2 database built for an interview.</li>
              <li><strong>ResumeSite</strong> — Full-stack resume website built with Java, Spring Boot, Maven, React, TypeScript, and Vite.</li>
            </ul>
          </article>
          <article>
            <h3>Personal Homelab</h3>
            <p>
              Run Docker containers on Ubuntu Linux servers; document complex
              setups, deploy automation with Bash and YAML, and write data
              extraction scripts for REST APIs. Hands-on experience spans
              coding, deployment, troubleshooting, and server, storage, and
              networking hardware.
            </p>
          </article>
        </div>
      </section>

      <section className="section education" id="education">
        <h2>Education</h2>
        <div className="job-heading">
          <div>
            <h3>B.S. in Computer Science</h3>
            <p className="company">Capital University <span>·</span> Bexley, Ohio</p>
          </div>
          <p className="dates">2014 – 2018</p>
        </div>
      </section>
    </main>
  )
}

function LinksPage() {
  return (
    <main className="resume links-page">
      <section className="section">
        <div className="links-heading">
          <h1>LINKS</h1>
          <p>Find me online.</p>
        </div>
        <div className="link-list">
          <a href="https://github.com/skylerlink/" target="_blank" rel="noreferrer">
            GitHub <span>github.com/skylerlink</span>
          </a>
          <a href="https://www.linkedin.com/in/skylerlink" target="_blank" rel="noreferrer">
            LinkedIn <span>linkedin.com/in/skylerlink</span>
          </a>
        </div>
      </section>
    </main>
  )
}

function App() {
  const [navOpen, setNavOpen] = useState(false)
  const [theme, setTheme] = useState<'dark' | 'light'>(() =>
    localStorage.getItem('theme') === 'light' ? 'light' : 'dark',
  )

  function toggleTheme() {
    const nextTheme = theme === 'dark' ? 'light' : 'dark'
    localStorage.setItem('theme', nextTheme)
    setTheme(nextTheme)
  }

  return (
    <div className="app-shell" data-theme={theme}>
      <aside
        className={`sidebar${navOpen ? ' sidebar-open' : ''}`}
        aria-hidden={!navOpen}
        inert={!navOpen}
      >
        <div className="sidebar-heading">
          <span>Navigation</span>
          <button
            className="sidebar-close"
            type="button"
            aria-label="Close navigation menu"
            onClick={() => setNavOpen(false)}
          >
            <X size={20} aria-hidden="true" />
          </button>
        </div>
        <nav aria-label="Main navigation">
          <NavLink
            to="/"
            end
            className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}
            onClick={() => setNavOpen(false)}
          >
            Resume
          </NavLink>
          <NavLink
            to="/links"
            className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}
            onClick={() => setNavOpen(false)}
          >
            Links
          </NavLink>
        </nav>
      </aside>
      {navOpen && (
        <button
          className="sidebar-backdrop"
          type="button"
          aria-label="Close navigation menu"
          onClick={() => setNavOpen(false)}
        />
      )}
      <div className="page">
        <header className="toolbar">
          <button
            className="menu-button"
            type="button"
            aria-label={navOpen ? 'Close navigation menu' : 'Open navigation menu'}
            aria-expanded={navOpen}
            onClick={() => setNavOpen(!navOpen)}
          >
            {navOpen
              ? <X size={22} aria-hidden="true" />
              : <Menu size={22} aria-hidden="true" />}
          </button>
          <button
            className="theme-button"
            type="button"
            aria-label={`Switch to ${theme === 'dark' ? 'light' : 'dark'} mode`}
            onClick={toggleTheme}
          >
            {theme === 'dark'
              ? <Sun size={20} aria-hidden="true" />
              : <Moon size={20} aria-hidden="true" />}
          </button>
        </header>
        <Routes>
          <Route path="/" element={<ResumePage />} />
          <Route path="/links" element={<LinksPage />} />
          <Route path="*" element={<ResumePage />} />
        </Routes>
      </div>
    </div>
  )
}

export default App
