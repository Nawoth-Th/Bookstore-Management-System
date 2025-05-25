/**
 * PubSub - Simple publish/subscribe pattern implementation
 * Allows components to communicate without direct dependencies
 */
const PubSub = (() => {
  const topics = {}
  let subUid = -1

  return {
    /**
     * Subscribe to an event
     * @param {string} topic - Event name
     * @param {function} callback - Function to call when event is published
     * @returns {string} Token used to unsubscribe
     */
    subscribe: (topic, callback) => {
      if (!topics[topic]) {
        topics[topic] = []
      }

      const token = (++subUid).toString()
      topics[topic].push({
        token: token,
        callback: callback,
      })

      return token
    },

    /**
     * Publish an event
     * @param {string} topic - Event name
     * @param {*} data - Data to pass to subscribers
     */
    publish: (topic, data) => {
      if (!topics[topic]) {
        return false
      }

      setTimeout(() => {
        const subscribers = topics[topic]
        subscribers.forEach((subscriber) => {
          subscriber.callback(data)
        })
      }, 0)

      return true
    },

    /**
     * Unsubscribe from an event
     * @param {string} token - Subscription token
     */
    unsubscribe: (token) => {
      for (const topic in topics) {
        if (topics.hasOwnProperty(topic)) {
          topics[topic] = topics[topic].filter((subscriber) => subscriber.token !== token)

          if (topics[topic].length === 0) {
            delete topics[topic]
          }
        }
      }
    },
  }
})()
