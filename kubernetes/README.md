# Kubernetes Deployment

## Project
Multi-Cloud DevSecOps Automation Platform

## Overview
Deployed the Spring Boot application on a local Kubernetes cluster using Docker Desktop.

## Kubernetes Components

- Deployment: `devsecops-app`
- Service: `devsecops-service`
- Container Image: `multi-cloud-devsecops:v4`
- Replicas: 3
- Service Type: NodePort
- Container Port: 8080
- NodePort: 30080

## Deployment

Apply Kubernetes configuration:

```bash
kubectl apply -f deployment.yaml -f service.yaml
```

## Verify Pods

```bash
kubectl get pods
```

## Verify Deployment

```bash
kubectl get deployment
```

## Verify Service

```bash
kubectl get services
```

## Scaling

Scale application to 3 replicas:

```bash
kubectl scale deployment devsecops-app --replicas=3
```

## Application Testing

Port forwarding:

```bash
kubectl port-forward service/devsecops-service 8082:8080
```

Open:

http://localhost:8082/api/health

## Health Check Result

```json
{
  "application": "Multi-Cloud DevSecOps Platform",
  "message": "Application is running successfully!",
  "status": "UP"
}
```

## Status

Kubernetes deployment and scaling successfully tested on Docker Desktop Kubernetes.
