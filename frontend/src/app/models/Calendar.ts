export type CalendarEvent = {
    "serieId": number,
    "name": string,
    "isPrivate": boolean,
    "fromDate": string,
    "fromTime": string | null,
    "toDate": string,
    "toTime": string | null,
    "repeatable": boolean,
}

export type CalendarDay = {
    "date": string,
    "events": CalendarEvent[],
}

export type CreateEventPayload = {
    "name": string,
    "private": boolean,
    "fromDate": string,
    "fromTime": string | null,
    "toDate": string,
    "toTime": string | null,
    "repeat": Repeat | null,
}

type Repeat = {
    "unit": '' | 'DAY' | 'WEEK' | 'MONTH' | 'YEAR',
    "interval": number,
}

export type CreateEventForm = {
    "name": string,
    "private": boolean,
    "fromDate": Date,
    "fromTime": string | null,
    "toDate": Date,
    "toTime": string | null,
    "repeat": Repeat | null,
} & Repeat;