"""Deterministic feature flag evaluation starter."""


class ConfigurationError(ValueError):
    """Raised for invalid flag configuration."""


class FeatureFlag:
    # Phase 1 TODO: support defaults and explicit user targeting.
    # Phase 2 TODO: add stable percentage rollout by user key.
    # Phase 3 TODO: evaluate ordered typed attribute rules.
    # Phase 4 TODO: validate configuration and return decision explanations.
    def __init__(self, config: dict):
        raise NotImplementedError("Phase 1 TODO: validate and retain configuration")

    def evaluate(self, user: dict) -> bool:
        raise NotImplementedError("Phase 1 TODO: resolve target override or default")

    def explain(self, user: dict) -> tuple[bool, str]:
        raise NotImplementedError("Phase 4 TODO: return value and matching reason")
