#!/bin/zsh

curl -i -X POST http://localhost:8080/api/beers \
  -H 'Content-Type: application/json' \
  -d '{
    "id":4,
    "name":"Lunch",
    "brewer":"Maine Brewing",
    "type":"Ale",
    "abv":7.0
  }'
