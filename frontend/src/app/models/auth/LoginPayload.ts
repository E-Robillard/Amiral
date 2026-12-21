export type RegisterPayload = {
    email: string,
    password: string,
    confirm?: string,
    firstname: string,
    birthdate: Date
}

export type LoginPayload = {
    email: string,
    password: string,
}

export type LoginResponse = {
    firstname: string,
    username: string,
    token: string,
}