technology stack:

- **Java 21**
- **Spring Boot 3.x**
- **Spring Security 6**
- **Keycloak** – Authorization Server / OpenID Connect Provider
- **OAuth 2.0 Authorization Code Flow with PKCE**
- **Maven**
- **Windows 10/11**
- **Postman or browser** for testing


##  How does the Authorization Server work internally?

An Authorization Server is responsible for issuing tokens and controlling access to protected resources.

We'll use Keycloak as our Authorization Server.

Download and install keycloak

curl.exe -L -o keycloak-26.8.3.zip https://github.com/keycloak/keycloak/releases/download/26.8.3/keycloak-26.8.3.zip



## **Step 1 – Create a Keycloak Realm**

A Realm is a logical security boundary or tenant.

In the Keycloak Admin Console:

1. Click the realm dropdown.
2. Select Create Realm.
3. Enter the realm name:

```
demo
```

4\. Click Create.

Your issuer URL becomes:

```
http://localhost:8080/realms/demo
```

Check the discovery document:

[Open OIDC discovery endpoint](http://localhost:8080/realms/demo/.well-known/openid-configuration?utm_source=chatgpt.com)

You should see the authorization endpoint, token endpoint, issuer, JWKS URI and other metadata.

## **Step 2 – Create a test user**

Navigate to:

`demo → Users → Create new user`

Example:

```
Username: john
Email: john@example.com
First name: John
Last name: Developer
```

Create the user.

Go to Credentials:

1. Set a password.
2. Disable Temporary for the local demo.
3. Save.

Now you have an identity to authenticate.

## **Step 3 – Create an OAuth2 Client**

Navigate to:

`demo → Clients → import client`

select file spring-web-client.json


**Spring Security handles:**

- Authorization request creation.
- PKCE generation.
- Redirecting to Keycloak.
- Receiving the authorization code.
- Token endpoint communication.
- ID token validation.
- Establishing the authenticated session.


**Expected behaviour:**

1. Spring redirects you to Keycloak.
2. Keycloak displays its login page.
3. Enter `john` and the password created earlier.
4. Keycloak redirects you to Spring Boot.
5. Spring Boot exchanges the code for tokens.
6. Spring Boot validates the ID token.
7. Your profile endpoint returns user claims.



- OAuth2 answers: *What is this client allowed to access?*
- OIDC answers: *Who is the authenticated user?*
- PKCE answers: *Can the client prove it is the same client that initiated the authorization request?*