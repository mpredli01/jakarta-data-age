#!/bin/zsh

curl -X DELETE http://localhost:8080/api/beers/3 \
  -H 'Content-Type: application/json' \
  -d '{"id":3}'
