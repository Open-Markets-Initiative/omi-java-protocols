package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.ComplianceId;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.Side;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;

/**
 * Represents the NewOrderIcebergResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * NewOrderIcebergResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderIcebergResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Iceberg Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 16;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #displayOrderId()} starts, from the message's start.
     */
    public static final int DISPLAY_ORDER_ID_OFFSET = 32;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 40;

    /**
     * Where {@link #flags2()} starts, from the message's start.
     */
    public static final int FLAGS_2_OFFSET = 48;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 64;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 68;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 72;

    /**
     * Where {@link #displayVarianceQty()} starts, from the message's start.
     */
    public static final int DISPLAY_VARIANCE_QTY_OFFSET = 76;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 80;

    /**
     * Where {@link #clOrdLinkId()} starts, from the message's start.
     */
    public static final int CL_ORD_LINK_ID_OFFSET = 84;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 88;

    /**
     * Where {@link #complianceId()} starts, from the message's start.
     */
    public static final int COMPLIANCE_ID_OFFSET = 89;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderIcebergResponseMessage() {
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
     * ClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * ExpireDate
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireDate() {
        return Codec.getLongLE(buffer, offset + EXPIRE_DATE_OFFSET);
    }

    /**
     * OrderID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * DisplayOrderID
     *
     * @return the value
     */
    public long displayOrderId() {
        return Codec.getLongLE(buffer, offset + DISPLAY_ORDER_ID_OFFSET);
    }

    /**
     * FlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long flags() {
        return Codec.getLongLE(buffer, offset + FLAGS_OFFSET);
    }

    /**
     * Day
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsDay() {
        return (flags() & 1L) != 0L;
    }

    /**
     * IOC
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsIoc() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * OTC
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsOtc() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * PosTransfer
     *
     * @return bit 3 of {@link #flags()}
     */
    public boolean flagsPosTransfer() {
        return ((flags() >>> 3) & 1L) != 0L;
    }

    /**
     * Collateral
     *
     * @return bit 4 of {@link #flags()}
     */
    public boolean flagsCollateral() {
        return ((flags() >>> 4) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 5 through 8 of {@link #flags()}
     */
    public int flagsUnusedBits6To() {
        return (int) ((flags() >>> 5) & 0xFL);
    }

    /**
     * DontCheckLimits
     *
     * @return bit 9 of {@link #flags()}
     */
    public boolean flagsDontCheckLimits() {
        return ((flags() >>> 9) & 1L) != 0L;
    }

    /**
     * 3 unused bits
     *
     * @return bits 10 through 12 of {@link #flags()}
     */
    public int flagsUnusedBits11To() {
        return (int) ((flags() >>> 10) & 0x7L);
    }

    /**
     * DueToCrossCancel
     *
     * @return bit 13 of {@link #flags()}
     */
    public boolean flagsDueToCrossCancel() {
        return ((flags() >>> 13) & 1L) != 0L;
    }

    /**
     * 5 unused bits
     *
     * @return bits 14 through 18 of {@link #flags()}
     */
    public int flagsUnusedBits15To() {
        return (int) ((flags() >>> 14) & 0x1FL);
    }

    /**
     * FOK
     *
     * @return bit 19 of {@link #flags()}
     */
    public boolean flagsFok() {
        return ((flags() >>> 19) & 1L) != 0L;
    }

    /**
     * Replace
     *
     * @return bit 20 of {@link #flags()}
     */
    public boolean flagsReplace() {
        return ((flags() >>> 20) & 1L) != 0L;
    }

    /**
     * Cancel
     *
     * @return bit 21 of {@link #flags()}
     */
    public boolean flagsCancel() {
        return ((flags() >>> 21) & 1L) != 0L;
    }

    /**
     * MassCancel
     *
     * @return bit 22 of {@link #flags()}
     */
    public boolean flagsMassCancel() {
        return ((flags() >>> 22) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 23 through 24 of {@link #flags()}
     */
    public int flagsUnusedBits24To() {
        return (int) ((flags() >>> 23) & 0x3L);
    }

    /**
     * Clearing
     *
     * @return bit 25 of {@link #flags()}
     */
    public boolean flagsClearing() {
        return ((flags() >>> 25) & 1L) != 0L;
    }

    /**
     * Negotiated
     *
     * @return bit 26 of {@link #flags()}
     */
    public boolean flagsNegotiated() {
        return ((flags() >>> 26) & 1L) != 0L;
    }

    /**
     * Multileg
     *
     * @return bit 27 of {@link #flags()}
     */
    public boolean flagsMultileg() {
        return ((flags() >>> 27) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 28 of {@link #flags()}
     */
    public boolean flagsUnusedBit29() {
        return ((flags() >>> 28) & 1L) != 0L;
    }

    /**
     * CrossTrade
     *
     * @return bit 29 of {@link #flags()}
     */
    public boolean flagsCrossTrade() {
        return ((flags() >>> 29) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 30 of {@link #flags()}
     */
    public boolean flagsUnusedBit31() {
        return ((flags() >>> 30) & 1L) != 0L;
    }

    /**
     * NegotiatedMatchByRef
     *
     * @return bit 31 of {@link #flags()}
     */
    public boolean flagsNegotiatedMatchByRef() {
        return ((flags() >>> 31) & 1L) != 0L;
    }

    /**
     * COD
     *
     * @return bit 32 of {@link #flags()}
     */
    public boolean flagsCod() {
        return ((flags() >>> 32) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 33 through 36 of {@link #flags()}
     */
    public int flagsUnusedBits34To() {
        return (int) ((flags() >>> 33) & 0xFL);
    }

    /**
     * UKS
     *
     * @return bit 37 of {@link #flags()}
     */
    public boolean flagsUks() {
        return ((flags() >>> 37) & 1L) != 0L;
    }

    /**
     * NCCRequest
     *
     * @return bit 38 of {@link #flags()}
     */
    public boolean flagsNccRequest() {
        return ((flags() >>> 38) & 1L) != 0L;
    }

    /**
     * NCC
     *
     * @return bit 39 of {@link #flags()}
     */
    public boolean flagsNcc() {
        return ((flags() >>> 39) & 1L) != 0L;
    }

    /**
     * LiqNettingRF
     *
     * @return bit 40 of {@link #flags()}
     */
    public boolean flagsLiqNettingRf() {
        return ((flags() >>> 40) & 1L) != 0L;
    }

    /**
     * ActiveSide
     *
     * @return bit 41 of {@link #flags()}
     */
    public boolean flagsActiveSide() {
        return ((flags() >>> 41) & 1L) != 0L;
    }

    /**
     * PassiveSide
     *
     * @return bit 42 of {@link #flags()}
     */
    public boolean flagsPassiveSide() {
        return ((flags() >>> 42) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 43 through 44 of {@link #flags()}
     */
    public int flagsUnusedBits44To() {
        return (int) ((flags() >>> 43) & 0x3L);
    }

    /**
     * Synthetic
     *
     * @return bit 45 of {@link #flags()}
     */
    public boolean flagsSynthetic() {
        return ((flags() >>> 45) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 46 of {@link #flags()}
     */
    public boolean flagsUnusedBit47() {
        return ((flags() >>> 46) & 1L) != 0L;
    }

    /**
     * Iceberg
     *
     * @return bit 47 of {@link #flags()}
     */
    public boolean flagsIceberg() {
        return ((flags() >>> 47) & 1L) != 0L;
    }

    /**
     * 5 unused bits
     *
     * @return bits 48 through 52 of {@link #flags()}
     */
    public int flagsUnusedBits49To() {
        return (int) ((flags() >>> 48) & 0x1FL);
    }

    /**
     * DisclosedIceberg
     *
     * @return bit 53 of {@link #flags()}
     */
    public boolean flagsDisclosedIceberg() {
        return ((flags() >>> 53) & 1L) != 0L;
    }

    /**
     * 6 unused bits
     *
     * @return bits 54 through 59 of {@link #flags()}
     */
    public int flagsUnusedBits55To() {
        return (int) ((flags() >>> 54) & 0x3FL);
    }

    /**
     * BOC
     *
     * @return bit 60 of {@link #flags()}
     */
    public boolean flagsBoc() {
        return ((flags() >>> 60) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 61 of {@link #flags()}
     */
    public boolean flagsUnusedBit62() {
        return ((flags() >>> 61) & 1L) != 0L;
    }

    /**
     * DuringDiscreteAuction
     *
     * @return bit 62 of {@link #flags()}
     */
    public boolean flagsDuringDiscreteAuction() {
        return ((flags() >>> 62) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 63 of {@link #flags()}
     */
    public boolean flagsReserved() {
        return ((flags() >>> 63) & 1L) != 0L;
    }

    /**
     * Flags2Set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long flags2() {
        return Codec.getLongLE(buffer, offset + FLAGS_2_OFFSET);
    }

    /**
     * Zero
     *
     * @return bit 0 of {@link #flags2()}
     */
    public boolean flags2Zero() {
        return (flags2() & 1L) != 0L;
    }

    /**
     * 63 reserved bits
     *
     * @return bits 1 through 63 of {@link #flags2()}
     */
    public long flags2Reserved2To() {
        return (flags2() >>> 1) & 0x7FFFFFFFFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayQty
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayVarianceQty
     *
     * @return the value
     */
    public long displayVarianceQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_VARIANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * TradingSessionID
     *
     * @return the value
     */
    public int tradingSessionId() {
        return Codec.getIntLE(buffer, offset + TRADING_SESSION_ID_OFFSET);
    }

    /**
     * ClOrdLinkID
     *
     * @return the value
     */
    public int clOrdLinkId() {
        return Codec.getIntLE(buffer, offset + CL_ORD_LINK_ID_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * ComplianceID
     *
     * @return the value, or null when the protocol declares none for {@link #complianceIdRaw()}
     */
    public ComplianceId complianceId() {
        return ComplianceId.get(complianceIdRaw());
    }

    /**
     * ComplianceID
     *
     * @return the value as it was sent
     */
    public char complianceIdRaw() {
        return (char) (buffer.getByte(offset + COMPLIANCE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", timestamp=").append(timestamp());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", orderId=").append(orderId());
        builder.append(", displayOrderId=").append(displayOrderId());
        builder.append(", flags=").append(flags());
        builder.append(", flags2=").append(flags2());
        builder.append(", price=").append(price());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", displayVarianceQty=").append(displayVarianceQty());
        builder.append(", tradingSessionId=").append(tradingSessionId());
        builder.append(", clOrdLinkId=").append(clOrdLinkId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ComplianceId complianceId = complianceId();
        if (complianceId == null) {
            builder.append(", complianceId=").append(complianceIdRaw());
        }
        else {
            builder.append(", complianceId=").append(complianceId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
