package omi.flyweights.cme.globex.mdp3.sbe.v1_11.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.UnderlyingSecurityAltIdSource;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Repo Underlyings Group.
 *
 * <p>
 * Number of underlying entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RepoUnderlyingsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 118;

    /**
     * Where {@link #underlyingSymbol()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #underlyingSecurityIdOptional()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #underlyingSecurityAltId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ALT_ID_OFFSET = 24;

    /**
     * Where {@link #underlyingSecurityAltIdSource()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ALT_ID_SOURCE_OFFSET = 36;

    /**
     * Where {@link #underlyingFinancialInstrumentFullName()} starts, from the entry's start.
     */
    public static final int UNDERLYING_FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET = 37;

    /**
     * Where {@link #underlyingSecurityType()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_TYPE_OFFSET = 72;

    /**
     * Where {@link #underlyingCountryOfIssue()} starts, from the entry's start.
     */
    public static final int UNDERLYING_COUNTRY_OF_ISSUE_OFFSET = 78;

    /**
     * Where {@link #underlyingIssuer()} starts, from the entry's start.
     */
    public static final int UNDERLYING_ISSUER_OFFSET = 80;

    /**
     * Where {@link #underlyingMaxLifeTime()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MAX_LIFE_TIME_OFFSET = 105;

    /**
     * Where {@link #underlyingMinDaysToMaturity()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MIN_DAYS_TO_MATURITY_OFFSET = 106;

    /**
     * Where {@link #underlyingInstrumentGuidOptional()} starts, from the entry's start.
     */
    public static final int UNDERLYING_INSTRUMENT_GUID_OPTIONAL_OFFSET = 108;

    /**
     * Where {@link #underlyingMaturityDate()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_DATE_OFFSET = 116;

    private final TextView underlyingSymbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityAltIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingFinancialInstrumentFullNameView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView underlyingCountryOfIssueView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView underlyingIssuerView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RepoUnderlyingsGroupEntry() {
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
     * Underlying Instrument Symbol (Contract Name)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Underlying Security ID as qualified by tag 305-UnderlyingSecurityIDSource. Provided only if the underlying is a Globex listed instrument, this value will be the same as that contained in Security Definition Tag 48-SecurityID.
     *
     * @return the value
     */
    public int underlyingSecurityIdOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SECURITY_ID_OPTIONAL_OFFSET);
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
     * Long Name of the Underlying Instrument. For the instruments listed on Globex this value will be the same as of that contained in Security Definition Tag 2714-FinancialInstrumentFullName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingFinancialInstrumentFullName() {
        return underlyingFinancialInstrumentFullNameView.wrap(buffer, offset + UNDERLYING_FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET);
    }

    /**
     * Underlying Security Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityType() {
        return underlyingSecurityTypeView.wrap(buffer, offset + UNDERLYING_SECURITY_TYPE_OFFSET);
    }

    /**
     * Underlying Security Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSecurityTypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_SECURITY_TYPE_OFFSET);
    }

    /**
     * Underlying Security's CountryOfIssue. See CountryOfIssue (470) field for description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCountryOfIssue() {
        return underlyingCountryOfIssueView.wrap(buffer, offset + UNDERLYING_COUNTRY_OF_ISSUE_OFFSET);
    }

    /**
     * Underlying Security's CountryOfIssue. See CountryOfIssue (470) field for description
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingCountryOfIssueRaw() {
        return (Codec.getShortBE(buffer, offset + UNDERLYING_COUNTRY_OF_ISSUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Underlying Security's Issuer. See Tag 106-Issuer field for description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuer() {
        return underlyingIssuerView.wrap(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Max life time of the underlying instruments qualifying for the GC basket in number of year. Will contain null value for Repo specials
     *
     * @return the value
     */
    public short underlyingMaxLifeTime() {
        return (short) (buffer.getByte(offset + UNDERLYING_MAX_LIFE_TIME_OFFSET) & 0xFF);
    }

    /**
     * Minimum days to maturity remaining of the underlying instruments to qualify for GC basket. Will contain null value for Repo specials
     *
     * @return the value
     */
    public int underlyingMinDaysToMaturity() {
        return Codec.getShortLE(buffer, offset + UNDERLYING_MIN_DAYS_TO_MATURITY_OFFSET) & 0xFFFF;
    }

    /**
     * Underlying GUID. For Repo specials populated with individual instrument GUID of the underlying security
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long underlyingInstrumentGuidOptional() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_INSTRUMENT_GUID_OPTIONAL_OFFSET);
    }

    /**
     * Underlying Security's Maturity Date. Will be populated with Maturity Date of the underlying security instrument for Repo Specials only
     *
     * @return the value
     */
    public int underlyingMaturityDate() {
        return Codec.getShortLE(buffer, offset + UNDERLYING_MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingSymbol=").append(underlyingSymbol());
        builder.append(", underlyingSecurityIdOptional=").append(underlyingSecurityIdOptional());
        builder.append(", underlyingSecurityAltId=").append(underlyingSecurityAltId());
        UnderlyingSecurityAltIdSource underlyingSecurityAltIdSource = underlyingSecurityAltIdSource();
        if (underlyingSecurityAltIdSource == null) {
            builder.append(", underlyingSecurityAltIdSource=").append(underlyingSecurityAltIdSourceRaw());
        }
        else {
            builder.append(", underlyingSecurityAltIdSource=").append(underlyingSecurityAltIdSource.name());
        }
        builder.append(", underlyingFinancialInstrumentFullName=").append(underlyingFinancialInstrumentFullName());
        builder.append(", underlyingSecurityType=").append(underlyingSecurityType());
        builder.append(", underlyingCountryOfIssue=").append(underlyingCountryOfIssue());
        builder.append(", underlyingIssuer=").append(underlyingIssuer());
        builder.append(", underlyingMaxLifeTime=").append(underlyingMaxLifeTime());
        builder.append(", underlyingMinDaysToMaturity=").append(underlyingMinDaysToMaturity());
        builder.append(", underlyingInstrumentGuidOptional=").append(Long.toUnsignedString(underlyingInstrumentGuidOptional()));
        builder.append(", underlyingMaturityDate=").append(underlyingMaturityDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
