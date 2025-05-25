import { Component } from "../core/Component.js"
import { HeroSection } from "../components/HeroSection.js"
import { BookCategories } from "../components/BookCategories.js"
import { FeaturedBooks } from "../components/FeaturedBooks.js"
import { PromoSection } from "../components/PromoSection.js"
import { Testimonials } from "../components/Testimonials.js"
import { Newsletter } from "../components/Newsletter.js"

export class HomePage extends Component {
  constructor(container) {
    super(container)
  }

  template() {
    return `
      <div>
        <div id="hero-section"></div>
        <div id="book-categories"></div>
        <div id="featured-books"></div>
        <div id="promo-section"></div>
        <div id="testimonials"></div>
        <div id="newsletter"></div>
      </div>
    `
  }

  mountChildren() {
    // Mount child components
    const heroSection = new HeroSection("#hero-section")
    const bookCategories = new BookCategories("#book-categories")
    const featuredBooks = new FeaturedBooks("#featured-books")
    const promoSection = new PromoSection("#promo-section")
    const testimonials = new Testimonials("#testimonials")
    const newsletter = new Newsletter("#newsletter")

    // Render child components
    heroSection.render()
    bookCategories.render()
    featuredBooks.render()
    promoSection.render()
    testimonials.render()
    newsletter.render()

    // Add to children array for cleanup
    this.children.push(heroSection, bookCategories, featuredBooks, promoSection, testimonials, newsletter)
  }
}
