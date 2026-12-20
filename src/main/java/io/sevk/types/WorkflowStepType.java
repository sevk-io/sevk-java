package io.sevk.types;

public enum WorkflowStepType {
    SEND_EMAIL,
    DELAY,
    WAIT_FOR_EVENT,
    CONDITION,
    UPDATE_CONTACT,
    SPLIT,
    WEBHOOK,
    ADD_TO_AUDIENCE,
    REMOVE_FROM_AUDIENCE,
    DELETE_CONTACT,
    EXIT
}
