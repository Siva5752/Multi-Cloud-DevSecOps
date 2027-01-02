# Multi-Cloud DevSecOps Automation Platform

## Project Overview

The Multi-Cloud DevSecOps Automation Platform is a project designed to automate application build, testing, containerization, security scanning, Kubernetes deployment, and monitoring.

It integrates DevOps and DevSecOps tools to demonstrate a continuous integration and deployment workflow.

**Project Status:** Local DevSecOps implementation completed. AWS and Azure cloud deployment are pending.

## Technologies Used

| Category | Tools |
|---|---|
| Programming | Java, Spring Boot |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| CI/CD | Jenkins |
| Containerization | Docker |
| Security Scanning | Trivy |
| Infrastructure as Code | Terraform |
| Container Orchestration | Kubernetes (Kind) |
| Monitoring | Prometheus, Grafana |
| Operating System | Ubuntu Linux |

## Project Architecture

1. Developer pushes application code to GitHub.
2. Jenkins fetches the source code.
3. Maven builds and tests the application.
4. Docker creates the application image.
5. Trivy scans the container image for vulnerabilities.
6. Kubernetes deploys the application locally.
7. Prometheus collects application metrics.
8. Grafana visualizes monitoring metrics through dashboards.

## Project Structure

```text
Multi-Cloud-DevSecOps/
│
├── application/       # Spring Boot application
├── docker/            # Dockerfile
├── jenkins/           # Jenkins configuration
├── kubernetes/        # Kubernetes manifests
├── terraform/         # AWS infrastructure configuration
├── azure/             # Azure project directory
├── security/          # Security scan documentation
├── monitoring/        # Prometheus and Grafana configuration
├── screenshots/       # Project screenshots
├── Jenkinsfile        # CI/CD pipeline
└── README.md
```

## Key Features

- Automated application build using Jenkins and Maven.
- Docker image creation and containerization.
- Container vulnerability scanning using Trivy.
- Local Kubernetes deployment using Kind.
- Infrastructure configuration using Terraform.
- Application metrics collection using Prometheus.
- Monitoring dashboards using Grafana.

## Application Health Check

The Spring Boot application provides a health endpoint:

```text
/api/health
```

Example response:

```json
{
  "application": "Multi-Cloud DevSecOps Platform",
  "message": "Application is running successfully!",
  "status": "UP"
}
```

## Monitoring

Prometheus and Grafana are configured for application monitoring.

- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

The Grafana dashboard includes:

- Prometheus Target Status
- Application CPU Usage
- JVM Memory Usage
- Application Uptime
- Tomcat Active Sessions

## Kubernetes Deployment

The application has been deployed locally using Kubernetes (Kind).

The deployment was verified with three running application pods.

Application access was tested using Kubernetes port forwarding:

```bash
kubectl port-forward service/devsecops-service 8082:8080
```

Application endpoint:

```text
http://localhost:8082/api/health
```

## Security Scanning

Trivy was used to scan the Docker image for vulnerabilities.

The final v4 scan report recorded:

- Critical: 0
- High: 0
- Medium: 45
- Low: 13

The scan results are available in the project repository.

## Terraform

Terraform configuration was created for AWS infrastructure, including:

- VPC
- Public Subnet
- Internet Gateway
- Route Table
- Security Group

Terraform initialization, formatting, and validation were successful.

Actual AWS infrastructure deployment is pending account approval.

## Cloud Deployment Status

| Platform | Status |
|---|---|
| Local Docker | Completed |
| Local Kubernetes | Completed |
| Jenkins CI Pipeline | Completed |
| Prometheus and Grafana | Completed |
| Terraform AWS Configuration | Validated |
| AWS Cloud Deployment | Pending |
| Azure Cloud Deployment | Pending |

## Future Enhancements

- Deploy the application on AWS.
- Configure Azure cloud infrastructure.
- Implement cloud-based Kubernetes deployment.
- Enhance automated security testing.
- Improve CI/CD pipeline automation.

## Author

**Siva**

B.E. Computer Science and Engineering Graduate

GitHub: https://github.com/Siva5752
