FROM golang:1.23-alpine AS build

WORKDIR /src

COPY . ./

RUN go get .

RUN go build -o main .

FROM alpine:latest

COPY --from=build /src/main /main

CMD ["/main"]