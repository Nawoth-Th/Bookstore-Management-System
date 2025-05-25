/**
 * Validation - Form validation utilities
 */
const Validation = (() => ({
  /**
   * Validate email format
   * @param {string} email - Email to validate
   * @returns {boolean} True if email is valid
   */
  isValidEmail: (email) => {
    const re =
      /^(([^<>()[\]\\.,;:\s@"]+(\.[^<>()[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/
    return re.test(String(email).toLowerCase())
  },

  /**
   * Validate password strength
   * @param {string} password - Password to validate
   * @returns {boolean} True if password is strong enough
   */
  isStrongPassword: (password) => {
    // At least 8 characters, 1 uppercase, 1 lowercase, 1 number
    const re = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/
    return re.test(password)
  },

  /**
   * Check if passwords match
   * @param {string} password - Password
   * @param {string} confirmPassword - Confirmation password
   * @returns {boolean} True if passwords match
   */
  passwordsMatch: (password, confirmPassword) => password === confirmPassword,

  /**
   * Validate required fields
   * @param {Object} data - Form data
   * @param {Array} requiredFields - List of required field names
   * @returns {Object} Validation result with isValid and errors
   */
  validateRequired: (data, requiredFields) => {
    const errors = {}
    let isValid = true

    requiredFields.forEach((field) => {
      if (!data[field] || data[field].trim() === "") {
        errors[field] = `${field} is required`
        isValid = false
      }
    })

    return { isValid, errors }
  },

  /**
   * Validate form data
   * @param {Object} data - Form data
   * @param {Object} rules - Validation rules
   * @returns {Object} Validation result with isValid and errors
   */
  validateForm: (data, rules) => {
    const errors = {}
    let isValid = true

    Object.entries(rules).forEach(([field, fieldRules]) => {
      // Required validation
      if (fieldRules.required && (!data[field] || data[field].trim() === "")) {
        errors[field] = fieldRules.message || `${field} is required`
        isValid = false
        return
      }

      // Skip other validations if field is empty and not required
      if (!data[field] || data[field].trim() === "") {
        return
      }

      // Email validation
      if (fieldRules.email && !Validation.isValidEmail(data[field])) {
        errors[field] = fieldRules.message || "Please enter a valid email address"
        isValid = false
      }

      // Min length validation
      if (fieldRules.minLength && data[field].length < fieldRules.minLength) {
        errors[field] = fieldRules.message || `${field} must be at least ${fieldRules.minLength} characters`
        isValid = false
      }

      // Max length validation
      if (fieldRules.maxLength && data[field].length > fieldRules.maxLength) {
        errors[field] = fieldRules.message || `${field} must be less than ${fieldRules.maxLength} characters`
        isValid = false
      }

      // Pattern validation
      if (fieldRules.pattern && !fieldRules.pattern.test(data[field])) {
        errors[field] = fieldRules.message || `${field} is invalid`
        isValid = false
      }

      // Custom validation
      if (fieldRules.validate && typeof fieldRules.validate === "function") {
        const customValidation = fieldRules.validate(data[field], data)
        if (customValidation !== true) {
          errors[field] = customValidation || fieldRules.message || `${field} is invalid`
          isValid = false
        }
      }
    })

    return { isValid, errors }
  },
}))()
