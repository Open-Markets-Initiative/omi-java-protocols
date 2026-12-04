package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.MassCancelRequestType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Qualifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TargetPartyRole;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderMassCancel message from the OrderEntry protocol.
 *
 * <p>
 * Message used to cancel multiple existing orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancel extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 0;

    /**
     * Where {@link #targetPartyRole()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ROLE_OFFSET = 1;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 2;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 6;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #shortCode()} starts, from the message's start.
     */
    public static final int SHORT_CODE_OFFSET = 14;

    /**
     * Where {@link #qualifier()} starts, from the message's start.
     */
    public static final int QUALIFIER_OFFSET = 18;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 19;

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancel() {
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
     * Mass cancel request type
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * Mass cancel request type
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Target party role filter selection field
     *
     * @return the value, or null when the protocol declares none for {@link #targetPartyRoleRaw()}
     */
    public TargetPartyRole targetPartyRole() {
        return TargetPartyRole.get(targetPartyRoleRaw());
    }

    /**
     * Target party role filter selection field
     *
     * @return the value as it was sent
     */
    public short targetPartyRoleRaw() {
        return (short) (buffer.getByte(offset + TARGET_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Used to identify the party targeted for the action specified in the message. Optional: Required for TargetPartyRole::SenderLocation/ClientID/ExecutingTrader/InvestmentDecisionMaker, otherwise 0
     *
     * @return the value
     */
    public long targetPartyId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the market segment for request type CancelOrdersForMarketSegment. Optional: Required for MassCancelRequestType::CancelOrdersForMarketSegment, otherwise 0
     *
     * @return the value
     */
    public long marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long shortCode() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #qualifierRaw()}
     */
    public Qualifier qualifier() {
        return Qualifier.get(qualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short qualifierRaw() {
        return (short) (buffer.getByte(offset + QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append("massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append("massCancelRequestType=").append(massCancelRequestType.name());
        }
        TargetPartyRole targetPartyRole = targetPartyRole();
        if (targetPartyRole == null) {
            builder.append(", targetPartyRole=").append(targetPartyRoleRaw());
        }
        else {
            builder.append(", targetPartyRole=").append(targetPartyRole.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", shortCode=").append(shortCode());
        Qualifier qualifier = qualifier();
        if (qualifier == null) {
            builder.append(", qualifier=").append(qualifierRaw());
        }
        else {
            builder.append(", qualifier=").append(qualifier.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
