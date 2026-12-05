# RetailFlow

A multi-store point-of-sale app with cashier checkout, inventory, refunds, shift reports, and store subscriptions.

## Local setup

1. Create a MySQL database named `pos` or set `DB_NAME` to your existing database. The backend reads `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, and `DB_PASSWORD`.
2. Set `JWT_SECRET` to a random secret of at least 32 bytes. For a fresh database, set `RETAILFLOW_ADMIN_EMAIL` and `RETAILFLOW_ADMIN_PASSWORD` to create the first administrator. Existing admin passwords are managed separately.
3. Run `bash ./mvnw spring-boot:run` from `pos-backend` with Java 17 or later. The API listens on port 5000.
4. Run `pnpm install --frozen-lockfile` and `pnpm dev` from `pos-frontend-vite`. Vite defaults to port 5173.

Set `RETAILFLOW_FRONTEND_ORIGIN` for a deployed frontend and `VITE_API_BASE_URL` for a deployed API. Set `SMTP_USERNAME` and `SMTP_PASSWORD` for password-reset emails, `RAZORPAY_KEY_ID` and `RAZORPAY_KEY_SECRET` for Razorpay, and `STRIPE_SECRET_KEY` for Stripe. Image uploads read `VITE_CLOUDINARY_CLOUD_NAME` and `VITE_CLOUDINARY_UPLOAD_PRESET`. Set `VITE_SUPPORT_EMAIL` to show your support address.
