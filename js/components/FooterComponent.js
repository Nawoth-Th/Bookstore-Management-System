import { Component } from "../core/Component.js"

export class FooterComponent extends Component {
  constructor(container) {
    super(container)
  }

  template() {
    return `
      <footer class="bg-muted/50 border-t">
        <div class="container py-12">
          <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
            <div class="md:col-span-1">
              <a href="/" class="inline-block mb-4">
                <span class="font-bold text-xl">Literati</span>
              </a>
              <p class="text-gray-600 mb-4">
                Your premier destination for books across all genres. Discover, read, and share the joy of literature.
              </p>
            </div>
            <div>
              <h3 class="font-medium text-lg mb-4">Quick Links</h3>
              <ul class="space-y-2">
                <li>
                  <a href="/books" class="text-gray-600 hover:text-gray-900">
                    All Books
                  </a>
                </li>
                <li>
                  <a href="/books/bestsellers" class="text-gray-600 hover:text-gray-900">
                    Bestsellers
                  </a>
                </li>
                <li>
                  <a href="/books/new-releases" class="text-gray-600 hover:text-gray-900">
                    New Releases
                  </a>
                </li>
                <li>
                  <a href="/books/coming-soon" class="text-gray-600 hover:text-gray-900">
                    Coming Soon
                  </a>
                </li>
                <li>
                  <a href="/books/sale" class="text-gray-600 hover:text-gray-900">
                    Books on Sale
                  </a>
                </li>
              </ul>
            </div>
            <div>
              <h3 class="font-medium text-lg mb-4">Contact Us</h3>
              <ul class="space-y-4">
                <li class="flex items-start">
                  <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 mr-2 text-gray-600">
                    <path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z"></path>
                    <circle cx="12" cy="10" r="3"></circle>
                  </svg>
                  <span class="text-gray-600">123 Book Street, Reading City, RC 12345</span>
                </li>
                <li class="flex items-center">
                  <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 mr-2 text-gray-600">
                    <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"></path>
                  </svg>
                  <span class="text-gray-600">(555) 123-4567</span>
                </li>
                <li class="flex items-center">
                  <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 mr-2 text-gray-600">
                    <path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"></path>
                    <polyline points="22,6 12,13 2,6"></polyline>
                  </svg>
                  <span class="text-gray-600">info@literati.com</span>
                </li>
              </ul>
            </div>
          </div>
          <div class="border-t mt-12 pt-8 text-center">
            <p class="text-sm text-gray-600">© 2024 Literati. All rights reserved.</p>
          </div>
        </div>
      </footer>
    `
  }
}
