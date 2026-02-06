@echo off
echo =========================================
echo Reiniciando deployments en OpenShift
echo =========================================

oc rollout restart deployment/app-authors
oc rollout restart deployment/app-books
oc rollout restart deployment/app-customers
oc rollout restart deployment/consul
oc rollout restart deployment/prometheus

echo.
echo =========================================
echo Monitoreando pods (Ctrl + C para salir)
echo =========================================

oc get pods -w
