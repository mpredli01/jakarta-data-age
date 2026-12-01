#!/bin/zsh

curl -i -X POST http://localhost:8080/api/beers \
  -H 'Content-Type: application/json' \
 -d '{
    "id":6,
    "name":"Red Dress Run Stout",
    "brewer":"Redlich Brewing",
    "type":"Stout",
    "abv":9.3
  }'
