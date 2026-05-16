#!/bin/bash

echo "========================================="
echo "  HttpArena Vagrant initlizing..."
echo "========================================="
    
# install packages
sudo apt-get update

sudo apt-get install -y \
  ca-certificates \
  curl \
  gnupg \
  lsb-release \
  git \
  make \
  python3 \
  python3-pip \
  jq \
  htop \
  sysstat \
  linux-tools-common \
  linux-tools-$(uname -r) \
  numactl \
  build-essential \
  pkg-config

# install Docker
if ! command -v docker &> /dev/null; then
  echo "Install Docker..."
  curl -fsSL https://download.docker.com/linux/ubuntu/gpg | sudo gpg --dearmor -o /usr/share/keyrings/docker-archive-keyring.gpg
  echo "deb [arch=$(dpkg --print-architecture) signed-by=/usr/share/keyrings/docker-archive-keyring.gpg] https://download.docker.com/linux/ubuntu $(lsb_release -cs) stable" | sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
  sudo apt-get update
  sudo apt-get install -y docker-ce docker-ce-cli containerd.io docker-compose-plugin
fi
    
# Add vagrant to docker group
sudo usermod -aG docker vagrant

# Config docker
sudo tee /etc/docker/daemon.json > /dev/null <<EOF
{
  "default-ulimits": {
    "nofile": {
      "Name": "nofile",
      "Hard": 1048576,
      "Soft": 1048576
    }
  },
  "log-driver": "json-file",
  "log-opts": {
    "max-size": "10m",
    "max-file": "3"
  }
}
EOF
    
# restart docker
sudo systemctl restart docker

# install Docker Compose V2
sudo docker compose version || echo "Docker Compose installed"

# change os options
sudo tee /etc/sysctl.conf > /dev/null <<EOF

# HttpArena 
net.core.somaxconn = 65535
net.core.netdev_max_backlog = 65535
net.ipv4.tcp_max_syn_backlog = 65535
net.ipv4.tcp_tw_reuse = 1
net.ipv4.tcp_fin_timeout = 30
net.ipv4.ip_local_port_range = 1024 65535
net.core.rmem_max = 134217728
net.core.wmem_max = 134217728
net.ipv4.tcp_rmem = 4096 87380 134217728
net.ipv4.tcp_wmem = 4096 65536 134217728
EOF

sudo sysctl -p /etc/sysctl.conf || true

# Install ip tools
sudo apt-get install -y iproute2 net-tools

echo "========================================="
echo "  Initlize succuessfully."
echo "========================================="