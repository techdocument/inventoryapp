FROM python:3.11-slim

WORKDIR /app

ENV PYTHONDONTWRITEBYTECODE 1
ENV PYTHONUNBUFFERED 1
# --- THE FIX: Tells Python to explicitly look in /app for modules ---
ENV PYTHONPATH=/app

# Copy the requirements file from the root into the container
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy the contents of your outer crm_project folder directly into /app
COPY crm_project/ .

EXPOSE 8080

# Run gunicorn pointing directly to the configuration application
CMD ["gunicorn", "--bind", "0.0.0.0:8080", "crm_project.wsgi:application"]