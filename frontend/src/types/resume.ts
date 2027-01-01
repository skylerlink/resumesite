export interface Profile {
  id: number
  eyebrow: string
  name: string
  summary: string
  phoneDisplay: string
  phoneHref: string
  email: string
  location: string
}

export interface Experience {
  id: number
  company: string
  location: string
  role: string
  dates: string
  bullets: string[]
}

export interface SkillCategory {
  id: number
  category: string
  items: string
}

export interface ProjectItem {
  name: string
  description: string
}

export interface ProjectGroup {
  id: number
  title: string
  linkLabel: string | null
  linkUrl: string | null
  description: string | null
  items: ProjectItem[]
}

export interface Education {
  id: number
  degree: string
  school: string
  location: string
  dates: string
}

export interface SocialLink {
  id: number
  label: string
  displayUrl: string
  url: string
}
