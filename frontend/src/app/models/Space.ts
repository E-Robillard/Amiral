export type MeResponse = {
    firstname: string,
    email: string,
    spaces: SpaceItemResponse[],
    invites: InviteResponse[],
}

export type SpaceItemResponse = {
    id: number,
    name: string,
}

export type InviteResponse = {
    code: string,
    space: SpaceItemResponse,
    from: MemberItem,
}

export type NewSpacePayload = {
    name: string,
}

export type NewSpaceResponse = {
    id: number,
    name: string,
}

export type SendInvitePayload = {
    email: string,
}

export type ConfirmInvitePayload = {
    code: string,
}

export type MemberItem = {
    email: string,
    firstname: string,
}

export type SentInvitation = {
    space: SpaceItemResponse,
    to: string,
    expires_at: string,
}