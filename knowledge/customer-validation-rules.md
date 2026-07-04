# Customer Validation Rules

## Overview

This document lists validation rules for customer data, including input constraints, format checks, cross-field validation, and business validations.

## Validation Categories

- Identity and personal information
- Contact data
- Account-related eligibility fields
- Status and lifecycle transitions

## Examples

- Required fields and allowed formats
- Value ranges and enumeration constraints
- Dependency rules across fields

## Customer Validation Rules

- `firstName`: required, max 50 chars
- `lastName`: required, max 50 chars
- `email`: valid email format
- `phone`: 10-15 digits
- `dateOfBirth`: must be in the past

## Enforcement

- Validation at API boundary
- Additional validation in backend processing
- Error messaging for failed validation
