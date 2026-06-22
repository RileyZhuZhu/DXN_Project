import defaultSettings from '@/settings'

const title = defaultSettings.title || '资源管理平台'

export default function getPageTitle(pageTitle) {
  if (pageTitle) {
    return `${ pageTitle } - ${ title }`
  }
  return `${ title }`
}
