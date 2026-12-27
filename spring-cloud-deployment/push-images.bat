
@echo off
setlocal

set "REGISTRY=europe-west1-docker.pkg.dev/servicelocal-463521/spring-cloud-images"

for %%N in (configserver eurekaserver surveillance maintenance gateway spring-cloud-frontend) do (

    echo.
    echo =========================================
    echo Publication de %%N:1.0
    echo =========================================

    docker tag %%N:1.0 %REGISTRY%/%%N:1.0

    if errorlevel 1 (
        echo ERREUR lors du tag de %%N
        exit /b 1
    )

    docker push %REGISTRY%/%%N:1.0

    if errorlevel 1 (
        echo ERREUR lors du push de %%N
        exit /b 1
    )
)

echo.
echo =========================================
echo LES SIX IMAGES SONT PUBLIEES
echo =========================================

endlocal
