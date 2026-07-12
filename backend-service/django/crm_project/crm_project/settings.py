import os

DATABASES = {
    'default': {
        'ENGINE': 'django.db.backends.postgresql',
        'NAME': 'postgres',
        'USER': os.environ.get('DB_USER', 'dbadmin'),
        'PASSWORD': os.environ.get('DB_PASSWORD', ''),
        'HOST': os.environ.get('DB_ENDPOINT', ''),
        'PORT': '5432',
    }
}

# Ensure allowed hosts accepts traffic forwarded from your ALB
ALLOWED_HOSTS = ['*']