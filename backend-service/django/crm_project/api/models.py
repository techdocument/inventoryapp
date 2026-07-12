from django.db import models

class Inventory(models.Model):
    item_name = models.CharField(max_length=255)
    sku = models.CharField(max_length=100, unique=True)
    quantity = models.IntegerField(default=0)
    location = models.CharField(max_length=255)

    class Meta:
        db_table = 'inventory'  # Maps exactly to your existing table name

class Route53Resource(models.Model):
    domain_name = models.CharField(max_length=255)
    record_type = models.CharField(max_length=10)
    value = models.TextField()
    ttl = models.IntegerField(default=300)

    class Meta:
        db_table = 'route53_resources'  # Maps exactly to your existing table name