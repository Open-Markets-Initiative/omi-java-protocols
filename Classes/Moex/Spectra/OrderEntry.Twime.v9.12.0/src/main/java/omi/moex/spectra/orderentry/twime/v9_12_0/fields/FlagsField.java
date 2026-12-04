package omi.moex.spectra.orderentry.twime.v9_12_0.fields;

import java.util.Objects;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.ByteOps;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Field;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.FieldKind;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.PrintOptions;

/**
 * FlagsSet bit set
 *
 * <p>A 8-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class FlagsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * This field's declared name.
     */
    public static final String NAME = "Flags";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = true;

    private long value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public long value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(long value) {
        this.value = value;
        markSet(true);
    }

    /**
     * Day
     *
     * @return bit 0 of the container
     */
    public boolean day() {
        return (value & 1L) != 0L;
    }

    /**
     * IOC
     *
     * @return bit 1 of the container
     */
    public boolean ioc() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * OTC
     *
     * @return bit 2 of the container
     */
    public boolean otc() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * PosTransfer
     *
     * @return bit 3 of the container
     */
    public boolean posTransfer() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Collateral
     *
     * @return bit 4 of the container
     */
    public boolean collateral() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 5 through 8 of the container
     */
    public int unusedBits6To() {
        return (int) ((value >>> 5) & 0xFL);
    }

    /**
     * DontCheckLimits
     *
     * @return bit 9 of the container
     */
    public boolean dontCheckLimits() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * 3 unused bits
     *
     * @return bits 10 through 12 of the container
     */
    public int unusedBits11To() {
        return (int) ((value >>> 10) & 0x7L);
    }

    /**
     * DueToCrossCancel
     *
     * @return bit 13 of the container
     */
    public boolean dueToCrossCancel() {
        return ((value >>> 13) & 1L) != 0L;
    }

    /**
     * 5 unused bits
     *
     * @return bits 14 through 18 of the container
     */
    public int unusedBits15To() {
        return (int) ((value >>> 14) & 0x1FL);
    }

    /**
     * FOK
     *
     * @return bit 19 of the container
     */
    public boolean fok() {
        return ((value >>> 19) & 1L) != 0L;
    }

    /**
     * Replace
     *
     * @return bit 20 of the container
     */
    public boolean replace() {
        return ((value >>> 20) & 1L) != 0L;
    }

    /**
     * Cancel
     *
     * @return bit 21 of the container
     */
    public boolean cancel() {
        return ((value >>> 21) & 1L) != 0L;
    }

    /**
     * MassCancel
     *
     * @return bit 22 of the container
     */
    public boolean massCancel() {
        return ((value >>> 22) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 23 through 24 of the container
     */
    public int unusedBits24To() {
        return (int) ((value >>> 23) & 0x3L);
    }

    /**
     * Clearing
     *
     * @return bit 25 of the container
     */
    public boolean clearing() {
        return ((value >>> 25) & 1L) != 0L;
    }

    /**
     * Negotiated
     *
     * @return bit 26 of the container
     */
    public boolean negotiated() {
        return ((value >>> 26) & 1L) != 0L;
    }

    /**
     * Multileg
     *
     * @return bit 27 of the container
     */
    public boolean multileg() {
        return ((value >>> 27) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 28 of the container
     */
    public boolean unusedBit29() {
        return ((value >>> 28) & 1L) != 0L;
    }

    /**
     * CrossTrade
     *
     * @return bit 29 of the container
     */
    public boolean crossTrade() {
        return ((value >>> 29) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 30 of the container
     */
    public boolean unusedBit31() {
        return ((value >>> 30) & 1L) != 0L;
    }

    /**
     * NegotiatedMatchByRef
     *
     * @return bit 31 of the container
     */
    public boolean negotiatedMatchByRef() {
        return ((value >>> 31) & 1L) != 0L;
    }

    /**
     * COD
     *
     * @return bit 32 of the container
     */
    public boolean cod() {
        return ((value >>> 32) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 33 through 36 of the container
     */
    public int unusedBits34To() {
        return (int) ((value >>> 33) & 0xFL);
    }

    /**
     * UKS
     *
     * @return bit 37 of the container
     */
    public boolean uks() {
        return ((value >>> 37) & 1L) != 0L;
    }

    /**
     * NCCRequest
     *
     * @return bit 38 of the container
     */
    public boolean nccRequest() {
        return ((value >>> 38) & 1L) != 0L;
    }

    /**
     * NCC
     *
     * @return bit 39 of the container
     */
    public boolean ncc() {
        return ((value >>> 39) & 1L) != 0L;
    }

    /**
     * LiqNettingRF
     *
     * @return bit 40 of the container
     */
    public boolean liqNettingRf() {
        return ((value >>> 40) & 1L) != 0L;
    }

    /**
     * ActiveSide
     *
     * @return bit 41 of the container
     */
    public boolean activeSide() {
        return ((value >>> 41) & 1L) != 0L;
    }

    /**
     * PassiveSide
     *
     * @return bit 42 of the container
     */
    public boolean passiveSide() {
        return ((value >>> 42) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 43 through 44 of the container
     */
    public int unusedBits44To() {
        return (int) ((value >>> 43) & 0x3L);
    }

    /**
     * Synthetic
     *
     * @return bit 45 of the container
     */
    public boolean synthetic() {
        return ((value >>> 45) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 46 of the container
     */
    public boolean unusedBit47() {
        return ((value >>> 46) & 1L) != 0L;
    }

    /**
     * Iceberg
     *
     * @return bit 47 of the container
     */
    public boolean iceberg() {
        return ((value >>> 47) & 1L) != 0L;
    }

    /**
     * 5 unused bits
     *
     * @return bits 48 through 52 of the container
     */
    public int unusedBits49To() {
        return (int) ((value >>> 48) & 0x1FL);
    }

    /**
     * DisclosedIceberg
     *
     * @return bit 53 of the container
     */
    public boolean disclosedIceberg() {
        return ((value >>> 53) & 1L) != 0L;
    }

    /**
     * 6 unused bits
     *
     * @return bits 54 through 59 of the container
     */
    public int unusedBits55To() {
        return (int) ((value >>> 54) & 0x3FL);
    }

    /**
     * BOC
     *
     * @return bit 60 of the container
     */
    public boolean boc() {
        return ((value >>> 60) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 61 of the container
     */
    public boolean unusedBit62() {
        return ((value >>> 61) & 1L) != 0L;
    }

    /**
     * DuringDiscreteAuction
     *
     * @return bit 62 of the container
     */
    public boolean duringDiscreteAuction() {
        return ((value >>> 62) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 63 of the container
     */
    public boolean reserved() {
        return ((value >>> 63) & 1L) != 0L;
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

        this.value = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = 0L;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Long.toHexString(value));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlagsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
