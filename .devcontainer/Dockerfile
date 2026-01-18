FROM mcr.microsoft.com/devcontainers/java:1-21-bullseye

# Install additional OS packages if needed.
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y install --no-install-recommends postgresql-client jq curl

# [Optional] Set the default shell to bash instead of sh
ENV SHELL /bin/bash
