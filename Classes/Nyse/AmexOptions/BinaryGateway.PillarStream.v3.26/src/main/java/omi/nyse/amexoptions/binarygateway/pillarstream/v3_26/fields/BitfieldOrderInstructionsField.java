package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields;

import java.math.BigInteger;
import java.util.Objects;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.FieldKind;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.PrintOptions;

/**
 * Order instructions, attributes, and modifiers for single-leg and complex options.
 *
 * <p>A 16-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class BitfieldOrderInstructionsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This field's declared name.
     */
    public static final String NAME = "BitfieldOrderInstructions";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = true;

    private BigInteger value = BigInteger.ZERO;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public BigInteger value() {
        return value;
    }

    /**
     * Sets the whole container.
     *
     * @param value the container's bits
     * @throws IllegalArgumentException when the value is negative or does not fit the container
     */
    public void value(BigInteger value) {
        if (value.signum() < 0 || value.bitLength() > BYTE_LENGTH * 8) {
            throw new IllegalArgumentException(NAME + " holds " + BYTE_LENGTH + " bytes, not " + value);
        }
        this.value = value;
        markSet(true);
    }

    /**
     * Reserved for future use
     *
     * @return bits 0 through 33 of the container
     */
    public long unused() {
        return (value.longValue() & 0x3FFFFFFFFL);
    }

    /**
     * Identifies the security type
     *
     * @return bits 34 through 38 of the container
     */
    public int securityType() {
        return (int) (value.shiftRight(34).longValue() & 0x1FL);
    }

    /**
     * Indicates sender capacity
     *
     * @return bits 39 through 43 of the container
     */
    public int customerOrFirm() {
        return (int) (value.shiftRight(39).longValue() & 0x1FL);
    }

    /**
     * Indicates open or close position
     *
     * @return bits 44 through 45 of the container
     */
    public int openClose() {
        return (int) (value.shiftRight(44).longValue() & 0x3L);
    }

    /**
     * Controls MPSubID usage for risk and self-trade prevention
     *
     * @return bits 46 through 50 of the container
     */
    public int subIdIndicator() {
        return (int) (value.shiftRight(46).longValue() & 0x1FL);
    }

    /**
     * Specifies special order handling or auction types
     *
     * @return bits 51 through 55 of the container
     */
    public int specialOrdType() {
        return (int) (value.shiftRight(51).longValue() & 0x1FL);
    }

    /**
     * Indicates whether a locate is required
     *
     * @return bits 56 through 57 of the container
     */
    public int locateReqd() {
        return (int) (value.shiftRight(56).longValue() & 0x3L);
    }

    /**
     * Marks order as retail or non-retail
     *
     * @return bits 58 through 62 of the container
     */
    public int retailIndicator() {
        return (int) (value.shiftRight(58).longValue() & 0x1FL);
    }

    /**
     * Controls attribution and BOLD exposure
     *
     * @return bits 63 through 67 of the container
     */
    public int attributedQuote() {
        return (int) (value.shiftRight(63).longValue() & 0x1FL);
    }

    /**
     * Defines order capacity
     *
     * @return bits 68 through 72 of the container
     */
    public int orderCapacity() {
        return (int) (value.shiftRight(68).longValue() & 0x1FL);
    }

    /**
     * Specifies market maker or special interest type
     *
     * @return bits 73 through 77 of the container
     */
    public int interestType() {
        return (int) (value.shiftRight(73).longValue() & 0x1FL);
    }

    /**
     * Specifies eligible trading sessions
     *
     * @return bits 78 through 82 of the container
     */
    public int tradingSessionId() {
        return (int) (value.shiftRight(78).longValue() & 0x1FL);
    }

    /**
     * Defines order duration
     *
     * @return bits 83 through 87 of the container
     */
    public int timeInForce() {
        return (int) (value.shiftRight(83).longValue() & 0x1FL);
    }

    /**
     * Controls proactive routing behavior
     *
     * @return bits 88 through 92 of the container
     */
    public int proactiveIfLocked() {
        return (int) (value.shiftRight(88).longValue() & 0x1FL);
    }

    /**
     * Defines self-trade prevention behavior
     *
     * @return bits 93 through 97 of the container
     */
    public int selfTradeType() {
        return (int) (value.shiftRight(93).longValue() & 0x1FL);
    }

    /**
     * Specifies cancel versus reprice behavior
     *
     * @return bits 98 through 102 of the container
     */
    public int cancelInsteadOfReprice() {
        return (int) (value.shiftRight(98).longValue() & 0x1FL);
    }

    /**
     * Defines routing instructions
     *
     * @return bits 103 through 107 of the container
     */
    public int routingInst() {
        return (int) (value.shiftRight(103).longValue() & 0x1FL);
    }

    /**
     * Specifies extended execution instructions
     *
     * @return bits 108 through 112 of the container
     */
    public int extendedExecInst() {
        return (int) (value.shiftRight(108).longValue() & 0x1FL);
    }

    /**
     * Defines execution instructions
     *
     * @return bits 113 through 117 of the container
     */
    public int execInst() {
        return (int) (value.shiftRight(113).longValue() & 0x1FL);
    }

    /**
     * Specifies order type
     *
     * @return bits 118 through 122 of the container
     */
    public int ordType() {
        return (int) (value.shiftRight(118).longValue() & 0x1FL);
    }

    /**
     * Specifies order side
     *
     * @return bits 123 through 127 of the container
     */
    public int side() {
        return (int) (value.shiftRight(123).longValue() & 0x1FL);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.BITFIELD;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public boolean parse(byte[] data, int offset) {
        if (offset < 0 || offset + BYTE_LENGTH > data.length) {
            return false;
        }

        byte[] wire = new byte[BYTE_LENGTH];
        for (int i = 0; i < BYTE_LENGTH; i++) {
            wire[i] = data[offset + (LITTLE_ENDIAN ? BYTE_LENGTH - 1 - i : i)];
        }
        this.value = new BigInteger(1, wire);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        byte[] wire = value == null ? new byte[0] : value.toByteArray();
        byte extension = (byte) (value != null && value.signum() < 0 ? -1 : 0);
        for (int i = 0; i < BYTE_LENGTH; i++) {
            int from = wire.length - 1 - i;
            data[offset + (LITTLE_ENDIAN ? i : BYTE_LENGTH - 1 - i)] = from >= 0 ? wire[from] : extension;
        }
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = BigInteger.ZERO;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(value.toString(16));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitfieldOrderInstructionsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value.equals(field.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value.hashCode());
    }
}
