import { useState } from 'react'
import { Menu, Moon, Sun, X } from 'lucide-react'
import { NavLink, Route, Routes } from 'react-router'
import { resumeApi } from './api/resumeApi'
import { useApiResource } from './hooks/useApiResource'
import './App.css'

function SectionLoading({ lines = 3 }: { lines?: number }) {
  return (
    <div className="section-status" role="status" aria-live="polite" aria-label="Loading section">
      {Array.from({ length: lines }).map((_, index) => (
        <div
          key={index}
          className={`skeleton-line${index === 0 ? ' skeleton-line-short' : ''}${index === lines - 1 ? ' skeleton-line-medium' : ''}`}
        />
      ))}
    </div>
  )
}

function SectionError({ section, onRetry }: { section: string; onRetry: () => void }) {
  return (
    <div className="section-error" role="alert">
      <p>Unable to load {section} right now.</p>
      <button type="button" className="retry-button" onClick={onRetry}>
        Retry
      </button>
    </div>
  )
}

function ResumePage() {
  const profile = useApiResource(resumeApi.getProfile)
  const experience = useApiResource(resumeApi.getExperience)
  const skills = useApiResource(resumeApi.getSkills)
  const projects = useApiResource(resumeApi.getProjects)
  const education = useApiResource(resumeApi.getEducation)

  return (
    <main className="resume">
      <header className="intro" id="top">
        {profile.loading && (
          <div className="intro-loading">
            <SectionLoading lines={4} />
          </div>
        )}
        {profile.error && (
          <SectionError section="profile" onRetry={profile.retry} />
        )}
        {profile.data && (
          <>
            <div>
              <p className="eyebrow">{profile.data.eyebrow}</p>
              <h1>{profile.data.name}</h1>
              <p className="summary">{profile.data.summary}</p>
            </div>
            <address className="contact">
              <a href={profile.data.phoneHref}>{profile.data.phoneDisplay}</a>
              <a href={`mailto:${profile.data.email}`}>{profile.data.email}</a>
              <span>{profile.data.location}</span>
            </address>
          </>
        )}
      </header>

      <section className="section" id="experience">
        <h2>Experience</h2>
        {experience.loading && <SectionLoading lines={5} />}
        {experience.error && <SectionError section="experience" onRetry={experience.retry} />}
        {experience.data?.map((job) => (
          <article className="job" key={job.id}>
            <div className="job-heading">
              <div>
                <h3>{job.role}</h3>
                <p className="company">{job.company} <span>·</span> {job.location}</p>
              </div>
              <p className="dates">{job.dates}</p>
            </div>
            <ul>
              {job.bullets.map((bullet, index) => <li key={`${job.id}-${index}`}>{bullet}</li>)}
            </ul>
          </article>
        ))}
      </section>

      <section className="section" id="skills">
        <h2>Technical Skills</h2>
        {skills.loading && <SectionLoading lines={4} />}
        {skills.error && <SectionError section="technical skills" onRetry={skills.retry} />}
        {skills.data && (
          <dl className="skills">
            {skills.data.map((skill) => (
              <div className="skill" key={skill.id}>
                <dt>{skill.category}</dt>
                <dd>{skill.items}</dd>
              </div>
            ))}
          </dl>
        )}
      </section>

      <section className="section" id="projects">
        <h2>Technical Projects</h2>
        {projects.loading && <SectionLoading lines={4} />}
        {projects.error && <SectionError section="technical projects" onRetry={projects.retry} />}
        {projects.data && (
          <div className="projects">
            {projects.data.map((group) => (
              <article key={group.id}>
                <h3>{group.title}</h3>
                {group.linkUrl && group.linkLabel && (
                  <p><a href={group.linkUrl} target="_blank" rel="noreferrer">{group.linkLabel}</a></p>
                )}
                {group.description && <p>{group.description}</p>}
                {group.items.length > 0 && (
                  <ul>
                    {group.items.map((item) => (
                      <li key={item.name}>
                        <strong>{item.name}</strong> — {item.description}
                      </li>
                    ))}
                  </ul>
                )}
              </article>
            ))}
          </div>
        )}
      </section>

      <section className="section education" id="education">
        <h2>Education</h2>
        {education.loading && <SectionLoading lines={2} />}
        {education.error && <SectionError section="education" onRetry={education.retry} />}
        {education.data?.map((entry) => (
          <div className="job-heading" key={entry.id}>
            <div>
              <h3>{entry.degree}</h3>
              <p className="company">{entry.school} <span>·</span> {entry.location}</p>
            </div>
            <p className="dates">{entry.dates}</p>
          </div>
        ))}
      </section>
    </main>
  )
}

function LinksPage() {
  const links = useApiResource(resumeApi.getLinks)

  return (
    <main className="resume links-page">
      <section className="section">
        <div className="links-heading">
          <h1>LINKS</h1>
          <p>Find me online.</p>
        </div>
        {links.loading && <SectionLoading lines={2} />}
        {links.error && <SectionError section="links" onRetry={links.retry} />}
        {links.data && (
          <div className="link-list">
            {links.data.map((link) => (
              <a key={link.id} href={link.url} target="_blank" rel="noreferrer">
                {link.label} <span>{link.displayUrl}</span>
              </a>
            ))}
          </div>
        )}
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
