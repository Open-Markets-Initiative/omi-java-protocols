package omi.flyweights.cme.globex.mdp3.sbe.v1_11.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.MdStreamId;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.UnderlyingSecurityAltIdSource;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Collateral Market Value Group.
 *
 * <p>
 * Number of data blocks listed in the Incremental message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CollateralMarketValueGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #underlyingSecurityAltId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ALT_ID_OFFSET = 0;

    /**
     * Where {@link #underlyingSecurityAltIdSource()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ALT_ID_SOURCE_OFFSET = 12;

    /**
     * Where {@link #collateralMarketPrice()} starts, from the entry's start.
     */
    public static final int COLLATERAL_MARKET_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #collateralMarketPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLATERAL_MARKET_PRICE_DECIMALS = 9;

    /**
     * Where {@link #dirtyPrice()} starts, from the entry's start.
     */
    public static final int DIRTY_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #dirtyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DIRTY_PRICE_DECIMALS = 9;

    /**
     * Where {@link #underlyingInstrumentGuid()} starts, from the entry's start.
     */
    public static final int UNDERLYING_INSTRUMENT_GUID_OFFSET = 29;

    /**
     * Where {@link #mdStreamId()} starts, from the entry's start.
     */
    public static final int MD_STREAM_ID_OFFSET = 37;

    private final TextView underlyingSecurityAltIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CollateralMarketValueGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Underlying Alternate Security identifier value as qualified by Tag 305-UnderlyingSecuityAltIDSource (e.g. CUSIP, ISIN, etc). For Repo special will contain underlying CUSIP or ISIN. For GC Repo may contain a synthetic CUSIP or ISIN representing a basket
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityAltId() {
        return underlyingSecurityAltIdView.wrap(buffer, offset + UNDERLYING_SECURITY_ALT_ID_OFFSET);
    }

    /**
     * Identifies class or source of the UnderlyingSecurityAltID (458) value
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingSecurityAltIdSourceRaw()}
     */
    public UnderlyingSecurityAltIdSource underlyingSecurityAltIdSource() {
        return UnderlyingSecurityAltIdSource.get(underlyingSecurityAltIdSourceRaw());
    }

    /**
     * Identifies class or source of the UnderlyingSecurityAltID (458) value
     *
     * @return the value as it was sent
     */
    public short underlyingSecurityAltIdSourceRaw() {
        return (short) (buffer.getByte(offset + UNDERLYING_SECURITY_ALT_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Market price of the collateral, either from external market sources or a result of trading activity on the platform. Clean price
     *
     * @return the raw integer, the value times ten to the power of COLLATERAL_MARKET_PRICE_DECIMALS
     */
    public long collateralMarketPrice() {
        return Codec.getLongLE(buffer, offset + COLLATERAL_MARKET_PRICE_OFFSET);
    }

    /**
     * Dirty Price
     *
     * @return the raw integer, the value times ten to the power of DIRTY_PRICE_DECIMALS
     */
    public long dirtyPrice() {
        return Codec.getLongLE(buffer, offset + DIRTY_PRICE_OFFSET);
    }

    /**
     * Underlying Instrument GUID. Collateral security identifier in REF Data API services
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long underlyingInstrumentGuid() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_INSTRUMENT_GUID_OFFSET);
    }

    /**
     * Source of the Clean Price
     *
     * @return the value, or null when the protocol declares none for {@link #mdStreamIdRaw()}
     */
    public MdStreamId mdStreamId() {
        return MdStreamId.get(mdStreamIdRaw());
    }

    /**
     * Source of the Clean Price
     *
     * @return the value as it was sent
     */
    public short mdStreamIdRaw() {
        return (short) (buffer.getByte(offset + MD_STREAM_ID_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSecurityAltId=").append(underlyingSecurityAltId());
        UnderlyingSecurityAltIdSource underlyingSecurityAltIdSource = underlyingSecurityAltIdSource();
        if (underlyingSecurityAltIdSource == null) {
            builder.append(", underlyingSecurityAltIdSource=").append(underlyingSecurityAltIdSourceRaw());
        }
        else {
            builder.append(", underlyingSecurityAltIdSource=").append(underlyingSecurityAltIdSource.name());
        }
        builder.append(", collateralMarketPrice=").append(collateralMarketPrice());
        builder.append(", dirtyPrice=").append(dirtyPrice());
        builder.append(", underlyingInstrumentGuid=").append(Long.toUnsignedString(underlyingInstrumentGuid()));
        MdStreamId mdStreamId = mdStreamId();
        if (mdStreamId == null) {
            builder.append(", mdStreamId=").append(mdStreamIdRaw());
        }
        else {
            builder.append(", mdStreamId=").append(mdStreamId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
