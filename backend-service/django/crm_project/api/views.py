from django.http import JsonResponse
from .models import Inventory, Route53Resource

def search_inventory(request):
    query = request.GET.get('query', '').strip()
    
    if query == "":
        results = Inventory.objects.all()
    else:
        # icontains handles Case-Insensitive Partial Match (LIKE %query%)
        results = Inventory.objects.filter(item_name__icontains=query)
        
    data = list(results.values('id', 'item_name', 'sku', 'quantity', 'location'))
    return JsonResponse(data, safe=False)

def search_route53(request):
    query = request.GET.get('query', '').strip()
    
    if query == "":
        results = Route53Resource.objects.all()
    else:
        results = Route53Resource.objects.filter(domain_name__icontains=query)
        
    data = list(results.values('id', 'domain_name', 'record_type', 'value', 'ttl'))
    return JsonResponse(data, safe=False)