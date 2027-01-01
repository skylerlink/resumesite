import type {
  Education,
  Experience,
  Profile,
  ProjectGroup,
  SkillCategory,
  SocialLink,
} from '../types/resume'

const rawApiBaseUrl = (import.meta.env.VITE_API_BASE_URL ?? '').trim()
export const API_BASE_URL = rawApiBaseUrl.replace(/\/+$/, '')

async function fetchJson<T>(path: string, signal?: AbortSignal): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: { Accept: 'application/json' },
    signal,
  })

  if (!response.ok) {
    throw new Error(`Request to ${path} failed with status ${response.status}`)
  }

  return (await response.json()) as T
}

export const resumeApi = {
  getProfile: (signal?: AbortSignal) => fetchJson<Profile>('/api/profile', signal),
  getExperience: (signal?: AbortSignal) => fetchJson<Experience[]>('/api/experience', signal),
  getSkills: (signal?: AbortSignal) => fetchJson<SkillCategory[]>('/api/skills', signal),
  getProjects: (signal?: AbortSignal) => fetchJson<ProjectGroup[]>('/api/projects', signal),
  getEducation: (signal?: AbortSignal) => fetchJson<Education[]>('/api/education', signal),
  getLinks: (signal?: AbortSignal) => fetchJson<SocialLink[]>('/api/links', signal),
}
