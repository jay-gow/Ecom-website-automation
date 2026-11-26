# Ecom-website-automation

Automation suite (**repo B**) for the ecommerce app:

- Source app (**repo A**): [jay-gow/Ecom-website](https://github.com/jay-gow/Ecom-website)
- Stack: **Java + Selenium + Cucumber + Page Object Model**
- Used by AutoCase as the MR / PR delivery target for generated tests

## Prerequisites

- JDK 17+
- Maven 3.9+
- Chrome (WebDriverManager resolves the driver)

## Configure base URL

```bash
export ECOM_BASE_URL=http://localhost:5173
```

Default is `http://localhost:5173` (Vite dev server for Ecom-website).

## Run tests

```bash
mvn -q test
```

## Layout

```
src/test/java/com/autocase/ecom/
  pages/     # Page objects (Home, Product, Cart, Navbar)
  steps/     # Cucumber step definitions
  hooks/     # Browser lifecycle
  runners/   # JUnit platform suite
  utils/     # Driver factory / config
src/test/resources/features/
  home.feature
  cart.feature
```

## AutoCase pairing

| Role | Repo |
|------|------|
| A – app under test | `https://github.com/jay-gow/Ecom-website.git` |
| B – this automation | `https://github.com/jay-gow/Ecom-website-automation.git` |
