from django.urls import path
from . import views

urlpatterns = [
    path('inventory/search', views.search_inventory),
    path('route53/search', views.search_route53),
]