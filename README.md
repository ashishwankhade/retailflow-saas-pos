# RetailFlow

RetailFlow is a full-stack point-of-sale and retail operations application for businesses that operate multiple stores and branches. Cashiers use it to process sales and reconcile shifts. Store and branch teams manage inventory, employees, customers, and reports. Platform administrators oversee store onboarding and subscription plans.

**Stack** · React 19 · Redux Toolkit · Vite · Java 17 · Spring Boot 3.5.3 · MySQL

## Features

| Area | What the application includes |
| --- | --- |
| Cashier checkout | Product search, cart management, discounts, customer selection, order history, and downloadable PDF receipts |
| Shifts and refunds | Start and close cashier shifts, review payment totals and net sales, and record refunds against sales |
| Catalog and inventory | Manage products and categories, maintain branch inventory, and review low-stock alerts |
| Store and branch operations | Create and manage stores and branches, assign staff, and view branch-level and store-wide dashboards |
| Analytics | Track sales trends, top products and cashiers, category sales, and payment-method breakdowns |
| Customer management | Manage customer records and look up customer order history |
| Platform administration | Review store registrations and statuses, moderate stores, and manage subscription plans |
| Subscription billing | Store subscriptions and upgrades, with Razorpay and Stripe integration code |
| Account management | JWT-based authentication, password-reset email, and dashboards selected by user role |

Subscription billing serves store plans. The cashier workflow records payment methods on retail orders.

## Architecture

```mermaid
flowchart LR
    UI["React dashboards and cashier terminal"] -->|"HTTP / JSON"| API["Spring Boot REST controllers"]
    API --> Services["Application services"]
    Services --> JPA["Spring Data JPA / Hibernate"]
    JPA --> DB[("MySQL")]
    Services --> Billing["Razorpay / Stripe"]
    Services --> SMTP["SMTP password reset"]
    UI --> Uploads["Cloudinary image uploads"]
```

The frontend uses React Router for navigation, Redux Toolkit for shared state and API workflows, and Axios for requests. Tailwind CSS and Radix UI support the interface, Recharts renders dashboards, and React PDF generates receipts. Spring Boot controllers handle API requests and delegate business logic to services. Spring Data JPA repositories handle persistence.

A store can contain multiple branches. Branch operations connect staff, inventory, orders, and cashier shifts. Refunds and payment summaries contribute to shift reporting. Subscriptions link stores to platform-managed plans.

| Role | Main interface |
| --- | --- |
| Platform administrator | `/super-admin` for store oversight and subscription plans |
| Store administrator or manager | `/store` for store operations, catalog, branches, and reporting |
| Branch administrator or manager | `/branch` for branch operations, inventory, and reporting |
| Branch cashier | `/cashier` for checkout, orders, refunds, and shifts |
| Customer | Customer role in the backend domain model and customer records in the POS |

See the [backend design notes](pos-backend/LOW_LEVEL_DESIGN.md) for more detail on models and services. The controller source is the reference for current routes.

## Run locally

You’ll need a Java 17 or later **JDK**, MySQL, Git, Node.js 22, and pnpm. The Maven Wrapper is included.

```bash
git clone https://github.com/ashishwankhade/retailflow-saas-pos.git
cd retailflow-saas-pos
```

### 1. Prepare MySQL

Create the local database and grant your development database user access to it. The default connection targets MySQL on port 3306.

```sql
CREATE DATABASE IF NOT EXISTS pos CHARACTER SET utf8mb4;
```

### 2. Start the API

Set the backend environment variables in your shell or IDE. Use credentials for your local database and choose a fresh administrator password. The app creates the first administrator when both bootstrap values are set and the email is new to the database.

```bash
export DB_NAME=pos
export DB_USERNAME=your_mysql_user
read -rsp 'MySQL password: ' DB_PASSWORD
export DB_PASSWORD
printf '\n'

export JWT_SECRET="$(openssl rand -hex 32)"
export RETAILFLOW_ADMIN_EMAIL=admin@example.test
read -rsp 'New RetailFlow admin password: ' RETAILFLOW_ADMIN_PASSWORD
export RETAILFLOW_ADMIN_PASSWORD
printf '\n'

cd pos-backend
./mvnw spring-boot:run
```

The API listens on `http://localhost:5000`. For repeat runs, reuse your securely stored JWT secret so existing sessions can still be verified.

### 3. Start the frontend

Open a second terminal from the repository root.

```bash
cd pos-frontend-vite
pnpm install --frozen-lockfile
pnpm dev
```

Open `http://localhost:5173`.

### 4. Try a sample sale

1. Sign in with the bootstrap administrator to review the platform dashboard.
2. Onboard a sample store, create a branch and cashier, and add products and branch inventory.
3. Sign in as the cashier and start a shift.
4. Record a sale and download the PDF receipt.
5. Close the shift and review its sales and payment totals.

## Configuration

### Backend environment variables

| Variable | Purpose |
| --- | --- |
| `DB_HOST`, `DB_PORT`, `DB_NAME` | MySQL server and database. Defaults are `localhost`, `3306`, and `pos`. |
| `DB_USERNAME`, `DB_PASSWORD` | MySQL credentials |
| `JWT_SECRET` | Required JWT signing secret of at least 32 bytes |
| `RETAILFLOW_ADMIN_EMAIL`, `RETAILFLOW_ADMIN_PASSWORD` | Optional bootstrap credentials for a new platform administrator |
| `RETAILFLOW_FRONTEND_ORIGIN` | Frontend origin for browser access, reset links, and payment callbacks. Defaults to `http://localhost:5173`. |
| `SMTP_USERNAME`, `SMTP_PASSWORD` | SMTP credentials for sending password-reset email |
| `RAZORPAY_KEY_ID`, `RAZORPAY_KEY_SECRET` | Razorpay credentials for subscription checkout |
| `STRIPE_SECRET_KEY`, `STRIPE_PUBLISHABLE_KEY` | Stripe integration settings |

### Frontend environment variables

Set these in your shell or in `pos-frontend-vite/.env.local`. Vite embeds `VITE_` values into the browser build, so use only public configuration here.

| Variable | Purpose |
| --- | --- |
| `VITE_API_BASE_URL` | API base URL. Defaults to `http://localhost:5000`. |
| `VITE_CLOUDINARY_CLOUD_NAME`, `VITE_CLOUDINARY_UPLOAD_PRESET` | Cloudinary settings for browser image uploads |
| `VITE_SUPPORT_EMAIL` | Optional support email shown on public pages |

## API overview

| Area | Base path or representative endpoints |
| --- | --- |
| Authentication | `POST /auth/signup`, `POST /auth/login`, `POST /auth/forgot-password`, `POST /auth/reset-password` |
| Store operations | `/api/stores`, `/api/branches`, `/api/employees` |
| Catalog and inventory | `/api/products`, `/api/categories`, `/api/inventories` |
| Sales, customers, and refunds | `/api/orders`, `/api/customers`, `/api/refunds` |
| Cashier shifts | `POST /api/shift-reports/start`, `GET /api/shift-reports/current`, `PATCH /api/shift-reports/end` |
| Analytics | `/api/store/analytics`, `/api/branch-analytics` |
| Platform administration and billing | `/api/super-admin`, `/api/super-admin/subscription-plans`, `/api/subscriptions` |

Authenticated API requests use the `Authorization: Bearer <token>` header.

## Repository layout

```text
retailflow-saas-pos/
├── pos-backend/
│   ├── src/main/java/com/retailflow/  # Controllers, services, models, repositories
│   ├── src/main/resources/            # Spring configuration and Docker Compose
│   ├── src/test/                      # Spring application context test
│   ├── LOW_LEVEL_DESIGN.md
│   └── pom.xml
└── pos-frontend-vite/
    ├── src/pages/                     # Public pages and role-specific dashboards
    ├── src/Redux Toolkit/             # State and API workflows
    ├── public/
    └── package.json
```

## Build and test

Run each command from the directory shown.

| Directory | Command | Purpose |
| --- | --- | --- |
| `pos-frontend-vite` | `pnpm build` | Create the frontend build in `dist/` |
| `pos-frontend-vite` | `pnpm preview` | Serve the compiled frontend locally |
| `pos-frontend-vite` | `pnpm lint` | Run ESLint |
| `pos-backend` | `./mvnw -DskipTests package` | Build the Spring Boot JAR in `target/` |
| `pos-backend` | `./mvnw test` | Run the backend context test with a configured local database and JWT secret |


## Source and licensing

The supplied source archives did not include a project license. Confirm the original license terms before redistribution or commercial use.
