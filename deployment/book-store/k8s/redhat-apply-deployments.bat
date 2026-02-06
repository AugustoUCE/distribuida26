@echo off
echo Aplicando todos los recursos en OpenShift...
echo.
oc apply -f db-postgres-deployment.yml
oc apply -f consul-deployment.yml
oc apply -f traefik-deployment.yml
echo Esperando algunos segundos para que Traefik se inicie correctamente...
timeout /t 10 /nobreak
oc apply -f app-authors-depoloyment.yml
oc apply -f app-books-depoloyment.yml
oc apply -f app-customers-depoloyment.yml


oc apply -f prometheus-deployment.yml
oc apply -f grafana-deployment.yml
oc apply -f app-react-deployment.yml



echo.
echo Todos los recursos aplicados.
pause
