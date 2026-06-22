/**
 * 文件下载工具
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/30 }
 */

// 导入方法
/*import { downloadFromApi } from '@/utils/download'

// 基本用法
downloadFromApi('/api/download/report', '月度报告.pdf', 'application/pdf')

// 带参数的用法
downloadFromApi(
  '/api/download/file',
  '数据表.xlsx',
  'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
  { id: 123, type: 'monthly' }
)

// 带自定义配置的用法
downloadFromApi(
  '/api/download/export',
  '导出数据.csv',
  'text/csv',
  {}, // 无查询参数
  {
    method: 'post',  // 使用POST方法
    data: { filters: { date: '2023-01-01', status: 'active' } }  // 请求体数据
  }
)*/


// 导入项目中封装好的request
import request from './request'

/**
 * 从API响应下载文件
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/30 }
 * @param {string} url - 接口地址
 * @param {string} fileName - 下载后的文件名
 * @param {string} mimeType - 文件MIME类型，可选
 * @param {Object} data - 请求参数，可选
 * @param {Object} options - 请求配置，可选
 */
export async function downloadFromApi(apiPromise, fileName, mimeType) {
  try {
    // 执行传入的API Promise获取响应
    const response = await apiPromise

    // 检查响应是否成功
    if (!response) {
      console.error('API请求失败:', response)
      return
    }

    // 从响应中获取数据
    const blob = new Blob([response.data], { type: mimeType });

    // 创建URL对象
    const downloadUrl = window.URL.createObjectURL(blob)

    // 创建一个隐藏的a标签
    const link = document.createElement('a')
    link.style.display = 'none'
    link.href = downloadUrl
    link.download = fileName || 'download'

    // 添加到DOM并触发点击
    document.body.appendChild(link)
    link.click()

    // 清理
    document.body.removeChild(link)
    window.URL.revokeObjectURL(downloadUrl)
  } catch (error) {
    console.error('下载文件出错:', error)
  }
}

/**
 * 本地下载文件
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/30 }
 * @param {string} url - 文件URL
 * @param {string} fileName - 下载后的文件名
 */
export function downloadLocalFile(url, fileName) {
  if (!url) {
    console.error('下载URL不能为空')
    return
  }

  // 创建一个隐藏的a标签
  const link = document.createElement('a')
  link.style.display = 'none'
  link.href = url

  // 设置下载文件名
  if (fileName) {
    link.download = fileName
  }

  // 添加到DOM并触发点击
  document.body.appendChild(link)
  link.click()

  // 清理
  document.body.removeChild(link)
}
