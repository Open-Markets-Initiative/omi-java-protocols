package omi.flyweights.siac.cts.input.cta.v2_8_b.messages.application;

import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.CancelErrorAction;
import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.InstrumentType;
import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.TradeThroughExemptIndicator;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Codec;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Flyweight;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Message;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.TextView;

/**
 * Represents the TradeCancelErrorMessage message from the Input protocol.
 *
 * <p>
 * Allows a Participant to cancel or error trade reports for CTA eligible Equity, Local Issue or Bond originally reported using a fixed message format.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #tradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 13;

    /**
     * Where {@link #originalParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 22;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 26;

    /**
     * Where {@link #cancelErrorAction()} starts, from the message's start.
     */
    public static final int CANCEL_ERROR_ACTION_OFFSET = 30;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelErrorMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and, when used jointly with certain Sale Conditions, describes the characteristics of a particular trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptIndicatorRaw()}
     */
    public TradeThroughExemptIndicator tradeThroughExemptIndicator() {
        return TradeThroughExemptIndicator.get(tradeThroughExemptIndicatorRaw());
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and, when used jointly with certain Sale Conditions, describes the characteristics of a particular trade
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityIdRaw()}
     */
    public TradeReportingFacilityId tradeReportingFacilityId() {
        return TradeReportingFacilityId.get(tradeReportingFacilityIdRaw());
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     *
     * @return the value as it was sent
     */
    public char tradeReportingFacilityIdRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_ID_OFFSET) & 0xFF);
    }

    /**
     * Participant Reference Number of the original transaction being corrected, cancelled or errored
     *
     * @return the value
     */
    public long originalParticipantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Number of seconds since Unix epoch 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
     *
     * @return the value, or null when the protocol declares none for {@link #cancelErrorActionRaw()}
     */
    public CancelErrorAction cancelErrorAction() {
        return CancelErrorAction.get(cancelErrorActionRaw());
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
     *
     * @return the value as it was sent
     */
    public char cancelErrorActionRaw() {
        return (char) (buffer.getByte(offset + CANCEL_ERROR_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        TradeThroughExemptIndicator tradeThroughExemptIndicator = tradeThroughExemptIndicator();
        if (tradeThroughExemptIndicator == null) {
            builder.append(", tradeThroughExemptIndicator=").append(tradeThroughExemptIndicatorRaw());
        }
        else {
            builder.append(", tradeThroughExemptIndicator=").append(tradeThroughExemptIndicator.name());
        }
        TradeReportingFacilityId tradeReportingFacilityId = tradeReportingFacilityId();
        if (tradeReportingFacilityId == null) {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityIdRaw());
        }
        else {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityId.name());
        }
        builder.append(", originalParticipantReferenceNumber=").append(originalParticipantReferenceNumber());
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        CancelErrorAction cancelErrorAction = cancelErrorAction();
        if (cancelErrorAction == null) {
            builder.append(", cancelErrorAction=").append(cancelErrorActionRaw());
        }
        else {
            builder.append(", cancelErrorAction=").append(cancelErrorAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
