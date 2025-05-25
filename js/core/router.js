/**
 * Router - Simple client-side router
 * Handles navigation without page reloads
 */
const Router = (() => {
  // Route definitions
  const routes = []
  let notFoundHandler = () => {
    document.getElementById("main-content").innerHTML = `
      <div class="container text-center">
        <h1>Page Not Found</h1>
        <p>The page you're looking for doesn't exist.</p>
        <a href="/" class="btn btn-primary">Go Home</a>
      </div>
    `
  }

  // Parse URL parameters
  function parseParams(url) {
    const params = {}
    const queryString = url.split("?")[1]

    if (queryString) {
      const pairs = queryString.split("&")
      pairs.forEach((pair) => {
        const [key, value] = pair.split("=")
        params[decodeURIComponent(key)] = decodeURIComponent(value || "")
      })
    }

    return params
  }

  // Extract route parameters
  function extractRouteParams(routePath, url) {
    const routeParts = routePath.split("/")
    const urlParts = url.split("/")
    const params = {}

    for (let i = 0; i < routeParts.length; i++) {
      if (routeParts[i].startsWith(":")) {
        const paramName = routeParts[i].slice(1)
        params[paramName] = urlParts[i]
      }
    }

    return params
  }

  // Check if route matches URL
  function matchRoute(routePath, url) {
    const routeParts = routePath.split("/")
    const urlParts = url.split("/")

    if (routeParts.length !== urlParts.length) {
      return false
    }

    for (let i = 0; i < routeParts.length; i++) {
      if (routeParts[i].startsWith(":")) {
        continue
      }

      if (routeParts[i] !== urlParts[i]) {
        return false
      }
    }

    return true
  }

  return {
    /**
     * Add a route
     * @param {string} path - URL path
     * @param {Function} handler - Function to call when route matches
     */
    add: function (path, handler) {
      routes.push({ path, handler })
      return this
    },

    /**
     * Set handler for 404 not found
     * @param {Function} handler - Function to call when no route matches
     */
    setNotFound: function (handler) {
      notFoundHandler = handler
      return this
    },

    /**
     * Navigate to a path
     * @param {string} path - URL path to navigate to
     * @param {Object} state - State to push to history
     */
    navigate: function (path, state = {}) {
      window.history.pushState(state, "", path)
      this.resolve()
    },

    /**
     * Resolve current route based on URL
     */
    resolve: () => {
      const url = window.location.pathname
      const queryParams = parseParams(window.location.search)

      // Find matching route
      for (const route of routes) {
        if (matchRoute(route.path, url)) {
          const routeParams = extractRouteParams(route.path, url)
          route.handler({ params: routeParams, query: queryParams })
          return
        }
      }

      // No route found
      notFoundHandler()
    },

    /**
     * Initialize router
     */
    init: function () {
      // Handle navigation
      window.addEventListener("popstate", () => this.resolve())

      // Intercept link clicks for SPA navigation
      document.addEventListener("click", (e) => {
        // Find closest anchor element
        let target = e.target
        while (target && target.tagName !== "A") {
          target = target.parentNode
          if (!target) return
        }

        // Check if link is internal
        if (
          target.getAttribute("href") &&
          target.getAttribute("href").startsWith("/") &&
          !target.getAttribute("target") &&
          !target.hasAttribute("download") &&
          !target.hasAttribute("data-bypass-router")
        ) {
          e.preventDefault()
          this.navigate(target.getAttribute("href"))
        }
      })

      // Initial route resolution
      this.resolve()
    },
  }
})()
